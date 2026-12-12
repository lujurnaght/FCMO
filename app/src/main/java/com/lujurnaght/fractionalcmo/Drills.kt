package com.lujurnaght.fractionalcmo

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import kotlinx.coroutines.launch

/** The two AI drills: (kind, title, one-line description). */
val DRILLS = listOf(
    Triple("flaw", "Find the flaws", "An AI wrote a confident plan with hidden mistakes. Catch them before the CEO does."),
    Triple("brief", "Brief the agents", "Write the brief an agent team needs to do real work well — and safely."),
)

/** Agent jobs a fractional CMO actually sets up, for the "Brief the agents" drill. */
private val AGENT_TASKS = listOf(
    "a weekly competitor-monitoring workflow that tracks websites, pricing pages, job posts and reviews",
    "weekly commentary on the ten-number dashboard, flagging anomalies for the CEO",
    "mining sales-call recordings for pains, objections, buying triggers and exact customer phrases",
    "producing paid-social creative variants for three angles from customer research",
    "researching Tier 1 target accounts and drafting first outreach lines for an SDR to review",
    "mining customer reviews (yours and competitors') to sharpen the messaging hierarchy",
    "drafting a behaviour-triggered onboarding email sequence for new trial users",
    "tracking how AI assistants describe the company for 30 category questions each month",
    "checking every landing page and ad against the messaging hierarchy before it goes live",
    "a weekly churn-risk summary from usage, support tickets and billing data for customer success",
    "drafting first versions of case studies from call transcripts and CRM results",
    "preparing the monthly board-pack marketing page from CRM and finance data",
)

private val COMPANIES = listOf(
    "ShiftWell — clinic-scheduling software, \$3.2M ARR, a 3-person marketing team (you, one marketer, an agency), selling to multi-practitioner clinics.",
    "Northline — a DTC outdoor-apparel brand, \$8M revenue, heavy on paid social, a retention marketer in-house and a creative studio on retainer.",
    "Crewline — PE-owned field-service software, \$22M revenue, a value creation plan to hit, nine marketing channels being cut to a few, customer success running upsell plays.",
)

private val BRIEF_KEY = listOf(
    "The outcome, who uses the output, and success criteria you can check",
    "Inputs and context: data sources, access, the positioning and voice guides",
    "Steps, tools allowed, and the exact output format",
    "Guardrails: what it must never do (invent facts, send anything externally, use restricted data)",
    "Human review gates: who checks what before anything is used or sent",
    "Cadence, cost and maintenance: how often it runs, how quality is tested, who owns it",
)

@Composable
fun DrillScreen(kind: String, nav: Nav) {
    var busy by remember { mutableStateOf(false) }
    var err by remember { mutableStateOf<String?>(null) }
    var result by remember { mutableStateOf<Score?>(null) }
    val d = Store.st.drills[kind]
    var answer by rememberSaveable(d?.t) { mutableStateOf(d?.answer.orEmpty()) }
    val title = DRILLS.first { it.first == kind }.second

    fun draw() {
        err = null; result = null; answer = ""
        if (kind == "brief") { Store.edit { it.copy(drills = it.drills + (kind to newBriefDrill())) }; return }
        if (!Groq.ready) { err = "Add your Groq key in Rank → Settings first."; return }
        busy = true
        AppScope.launch {
            runCatching { Groq.newFlawHunt() }
                .onSuccess { nd -> Store.edit { it.copy(drills = it.drills + (kind to nd)) } }
                .onFailure { err = it.message }
            busy = false
        }
    }
    LaunchedEffect(Unit) { if (d == null && (kind == "brief" || Groq.ready)) draw() }

    Page {
        BackRow("Back", nav.back)
        Label(title)
        Gap(10)
        if (d == null) {
            Text(if (busy) "Preparing the drill…" else "No drill yet.", style = T.h1)
            Gap(14)
            if (!busy) PrimaryButton("Start", Modifier.fillMaxWidth()) { draw() }
            err?.let { Gap(14); Text(it, style = T.strong) }
            return@Page
        }
        Text(d.title, style = T.h1)
        Gap(14)
        Text(d.context, style = T.body)
        Gap(18)
        InkPanel {
            Label(if (kind == "flaw") "The AI-written plan" else "The job to delegate", color = P.onInkDim)
            Gap(10)
            d.artefact.split("\n\n").forEach { p -> Text(p.trim(), style = T.body.copy(color = P.onInk)); Gap(8) }
        }
        Gap(14)
        Text(
            if (kind == "flaw") "List every serious problem you find: where it is in the plan, why it's wrong for this company, why it matters commercially, and what you'd do instead."
            else "Write the brief you'd give an agent team (and the person who runs it). Make it good enough that the output could be trusted.",
            style = T.small,
        )
        Gap(18)
        val r = result
        val graded = r != null || d.score >= 0
        if (graded) {
            if (r != null) ScoreView(r) else {
                Label("Your answer"); Gap(6); Text(d.answer, style = T.body); Gap(20)
                ScoreView(Score(d.score, emptyList(), d.verdict, "", d.elite))
            }
            Gap(22)
            Label(if (kind == "flaw") "What was planted" else "What a strong brief covers", color = P.ink)
            Gap(10)
            Bullets(d.key)
            Gap(22)
            PrimaryButton(if (busy) "Preparing…" else "New drill", Modifier.fillMaxWidth(), enabled = !busy) { draw() }
        } else {
            Input(answer, { v ->
                answer = v
                Store.edit { st -> st.drills[kind]?.takeIf { it.t == d.t && it.score < 0 }?.let { st.copy(drills = st.drills + (kind to it.copy(answer = v))) } ?: st }
            }, if (kind == "flaw") "Flaw 1: … Why it matters: … Instead: …" else "Outcome… Inputs… Steps and output… Guardrails… Review… Cadence…", singleLine = false, minLines = 10)
            Gap(14)
            PrimaryButton(if (busy) "The panel is reading…" else "Submit to the panel", Modifier.fillMaxWidth(), enabled = !busy && Groq.ready && answer.trim().length > 40) {
                if (busy) return@PrimaryButton
                busy = true; err = null
                AppScope.launch {
                    runCatching { if (kind == "flaw") Groq.gradeFlawHunt(d, answer.trim()) else Groq.gradeBrief(d, answer.trim()) }
                        .onSuccess { sc ->
                            Store.edit { it.copy(drills = it.drills + (kind to d.copy(answer = answer.trim(), score = sc.score, verdict = sc.verdict, elite = sc.elite))) }
                            val firstToday = Store.st.events.none { it.kind == "drill" && it.label.startsWith("$title:") && dayOf(it.t) == today() }
                            Store.award("drill", "$title: ${d.title} (${sc.score})", if (firstToday) sc.score / 3 + 5 else sc.score / 10)
                            result = sc
                        }
                        .onFailure { err = it.message }
                    busy = false
                }
            }
            Gap(8)
            Text(if (!Groq.ready) "Add your Groq key in Rank → Settings." else "Your first drill of each kind today earns a third of your score in XP, plus 5; later ones earn a tenth.", style = T.small)
            Gap(10)
            GhostButton(if (busy) "Preparing…" else "Skip — draw a different one", Modifier.fillMaxWidth(), enabled = !busy) { draw() }
        }
        err?.let { Gap(14); Text(it, style = T.strong) }
    }
}

/** Builds a "Brief the agents" drill locally: no AI call needed to set it. */
fun newBriefDrill(): Drill {
    val task = AGENT_TASKS.random()
    val company = COMPANIES.random()
    return Drill("brief", now(), "Delegate: " + task.substringBefore(",").replaceFirstChar { it.uppercase() }.take(70), company, "Set up and brief $task.", BRIEF_KEY)
}

/** A starting list for "Your offer vs AI": typical fractional CMO work with a first guess at today's AI share. */
val DEFAULT_EXPOSURE = listOf(
    Exposure("Strategy: diagnosis, bets, what to stop", 0, 25),
    Exposure("CEO and board relationship", 0, 0),
    Exposure("Leading the team and agencies", 0, 25),
    Exposure("Research: market, competitors, accounts", 0, 75),
    Exposure("Writing plans, memos and reports", 0, 50),
    Exposure("Content and campaign production", 0, 75),
    Exposure("Data analysis and dashboards", 0, 75),
    Exposure("Your own sales calls and closing", 0, 25),
    Exposure("Outreach and prospecting", 0, 50),
    Exposure("Hiring and coaching people", 0, 25),
)
