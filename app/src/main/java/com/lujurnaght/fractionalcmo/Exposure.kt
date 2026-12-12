package com.lujurnaght.fractionalcmo

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import java.time.temporal.ChronoUnit

/** "Your offer vs AI": where your hours go, how much of each AI can already do, and a quarterly re-score. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ExposureBlock(s: St) {
    var busy by remember { mutableStateOf(false) }
    var err by remember { mutableStateOf<String?>(null) }
    val items = s.exposure.ifEmpty { DEFAULT_EXPOSURE }
    fun set(i: Int, e: Exposure) = Store.edit { st ->
        val cur = st.exposure.ifEmpty { DEFAULT_EXPOSURE }.toMutableList(); cur[i] = e; st.copy(exposure = cur, exposurePlan = "")
    }

    Text("Hours a month on each part of your work, and how much of it AI can already do. Move your time toward what it can't — and re-score every quarter.", style = T.small)
    Gap(10)
    items.forEachIndexed { i, e ->
        Column(Modifier.fillMaxWidth().padding(vertical = 10.dp)) {
            Text(e.task, style = T.strong)
            Gap(6)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Input(if (e.hours == 0) "" else e.hours.toString(), { v -> set(i, e.copy(hours = v.filter(Char::isDigit).take(3).toIntOrNull() ?: 0)) }, "h/mo", Modifier.width(84.dp), numeric = true)
                Spacer(Modifier.width(10.dp))
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf(0, 25, 50, 75, 100).forEach { v -> Chip("$v%", e.ai == v) { set(i, e.copy(ai = v)) } }
                }
            }
        }
        Rule()
    }
    val total = items.sumOf { it.hours }
    val aiHours = items.sumOf { it.hours * it.ai } / 100
    Gap(14)
    if (total > 0) {
        Row(verticalAlignment = Alignment.Bottom) {
            Figure("${aiHours * 100 / total}%", "of your hours AI can largely do", Modifier.weight(1f), sub = "$aiHours of $total h a month")
        }
        Gap(12)
    }
    val days = if (s.exposureScored == 0L) null else ChronoUnit.DAYS.between(java.time.Instant.ofEpochMilli(s.exposureScored).atZone(java.time.ZoneId.systemDefault()).toLocalDate(), java.time.LocalDate.now())
    Text(
        when {
            days == null -> "Not scored yet. Fill in your hours, set the AI share honestly, then mark it scored."
            days > 90 -> "Last scored ${shortDay(s.exposureScored)} — over a quarter ago. AI has moved since; re-score it."
            else -> "Last scored ${shortDay(s.exposureScored)}."
        },
        style = T.small.copy(color = if (days == null || days > 90) P.ink else P.grey),
    )
    Gap(10)
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        GhostButton("Mark scored today", Modifier.weight(1f), enabled = total > 0) { Store.edit { it.copy(exposureScored = now()) } }
        PrimaryButton(if (busy) "Thinking…" else "Get a plan", Modifier.weight(1f), enabled = !busy && total > 0 && Groq.ready) {
            if (busy) return@PrimaryButton
            busy = true; err = null
            AppScope.launch {
                runCatching { Groq.exposurePlan(items) }
                    .onSuccess { plan -> Store.edit { it.copy(exposurePlan = plan) } }
                    .onFailure { err = it.message }
                busy = false
            }
        }
    }
    if (!Groq.ready) { Gap(6); Text("Add your Groq key in Rank → Settings to get a plan.", style = T.small) }
    err?.let { Gap(10); Text(it, style = T.strong) }
    if (s.exposurePlan.isNotBlank()) {
        Gap(16)
        InkPanel {
            Label("Your plan", color = P.onInkDim)
            Gap(8)
            Text(s.exposurePlan, style = T.body.copy(color = P.onInk))
        }
    }
}
