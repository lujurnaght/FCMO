package com.lujurnaght.fractionalcmo

/** Track: Selling & closing. From first call to signed retainer. */
val CLOSING = Track("closing", "Selling & closing", "Qualify, diagnose, propose, negotiate, sign.", listOf(

    Lesson("clo4", "Qualify fast, disqualify faster", 5, """
Your scarcest resource is selling time. The best closers spend it only on deals that can close, and they say no early and kindly to the rest.

Mahan Khalsa's principle: "no" is a fine answer — "maybe" is the expensive one. A quick no frees you; a long maybe eats weeks.

Qualify on four things, in your first conversation:
- Pain: is there a real, felt problem — not just curiosity? Ask what happens if nothing changes.
- Fit: are they inside your niche and at a stage where a fractional makes sense? Pre-product-market-fit companies usually need a founder doing sales, not a CMO.
- Power: who decides, who influences, who signs? At this stage it's usually the CEO; with PE-backed companies, the operating partner matters.
- Means: can they pay? Ask directly: "Have you set aside budget for this, or would this be new money?" Founders respect the question.

Red flags: they want strategy and execution for the price of a junior; they've churned through several marketers in a year; they won't give you access to data or customers; the founder "wants marketing" but can't say what success looks like.

Disqualifying isn't rude. "Honestly, I don't think I'm the right fit yet — at your stage I'd spend the money on a strong SDR first" builds enormous trust, and those founders come back later — or refer you.
""".trim(),
        listOf(
            "Qualify every lead on pain, fit, power and means in call one.",
            "Ask about budget directly and early.",
            "Disqualify generously — with advice — when it's not a fit.",
        ),
        listOf(
            QA("A prospect has been 'very interested' for three months but never commits. What does Khalsa say about this?", "'No' is a fine answer; 'maybe' is the expensive one — push for a clear decision or close the file."),
            QA("Ten minutes into a call, how do you know if this is a real opportunity? Name the four things to qualify.", "Pain, fit, power and means."),
            QA("The prospect wants strategy plus execution for a junior's salary, has churned three marketers, and won't share data. What do you do?", "Three red flags — disqualify politely, or reframe the engagement before going further."),
            QA("A founder can't say what success would look like but 'definitely wants marketing'. Qualify or disqualify?", "Red flag: no clear pain or outcome. Ask what happens if nothing changes in six months; if there's still no answer, disqualify kindly with advice."),
        ),
        example = """
Founder: "We're pre-revenue but we raised a seed. I want a CMO to build the brand."
Strong response: "Thanks for being open. At pre-revenue, I'd be selling you a plan with no data to test it against, and you'd be paying CMO rates for experiments a founder should run. My honest advice: get your first ten customers yourself, then call me — that's when a pipeline machine pays for itself."

Elsewhere — qualifying a PE-backed prospect: pain = the VCP's commercial lines are behind; fit = trades or vertical software, newly acquired; power = CEO plus operating partner (both must be in the second call); means = the fund's value creation budget, often separate from the marketing budget. The question that qualified fastest: "Which lines of the value creation plan are behind, and by how much?"
""".trim(),
        exercise = Exercise(
            "Write the four questions you'd ask to qualify a lead in your niche (one per area), and one sentence you'd use to disqualify a poor fit gracefully.",
            listOf("Questions are sharp and natural", "Covers pain, fit, power, means", "Budget asked directly", "Disqualification builds trust"),
        ),
        sources = listOf("Mahan Khalsa — Let's Get Real or Let's Not Play", "David Sandler — the Sandler selling system (pain, budget, decision)"),
        breaks = """
Disqualifying fast is right when your pipeline is healthy. When you're new and have few conversations, a 'maybe' can be worth nurturing — just keep it out of your forecast and limit the time you give it.

Asking about budget directly works with founders. In larger organisations, budget may not exist yet for something new; ask about the cost of the problem and the decision process instead, and help them build the case.

And some red flags are context: a company that churned through marketers may have had bad hires, not a bad CEO. Ask what happened and listen before deciding.
""".trim(),
    ),

    Lesson("clo5", "Run the first call like a pro", 5, """
The first two minutes decide who leads the call. If you don't set the frame, the founder will — usually as "so, tell me about yourself", which turns you into a vendor pitching.

Open with an upfront contract (from the Sandler system): agree time, purpose, agenda, and the possible outcomes.

"We've got 30 minutes — still good? I'd like to understand what's going on with growth, share how I'd think about it, and at the end we can decide together whether a next step makes sense. If it doesn't, it's completely fine to say so. Sound fair?"

That last line matters: giving them permission to say no lowers their guard and makes a real yes more likely.

Then ask, don't pitch. Your credibility comes from the quality of your questions, not from your slides. A good split: they talk 70%, you talk 30%.

Take notes in their exact words — you'll reuse them in the recap and proposal.

Close the call with a clear next step and a date, even if the step is small: "I'll send a recap today; let's book 45 minutes on Thursday with your head of sales to look at the funnel."

Avoid: presenting a deck, listing services, giving away your full diagnosis on the call (show you can see the problem; save the plan for the paid work).
""".trim(),
        listOf(
            "Open every call with an upfront contract: time, purpose, agenda, outcomes.",
            "Talk 30%, listen 70%, write down their exact words.",
            "End with a dated next step.",
        ),
        listOf(
            QA("The call starts with small talk and no agenda. What upfront contract should you set?", "Time, purpose, agenda and the possible outcomes — including no."),
            QA("Why tell a prospect at the start that 'no' is a fine outcome?", "It lowers their guard and makes a real yes more likely."),
            QA("The founder asks you to lay out your full plan on the first call. What do you hold back?", "The full diagnosis and plan — show you see the problem, save the solution for paid work."),
            QA("The founder opens with, 'So, tell me about yourself.' What do you do?", "Answer in one sentence, then set the frame: propose the upfront contract (time, purpose, agenda, outcomes including no) and start with questions about their situation."),
        ),
        example = """
Maya (CEO, ShiftWell): "So — what do you do exactly?"
Weak: "I'm a fractional CMO with fifteen years of experience in..."
Strong: "Happy to cover that — but you'll get more out of this if I understand your situation first. You mentioned growth's been flat. When did you first notice it, and what did the board plan for this year?"

Elsewhere — a first call with a PE operating partner: the upfront contract included the fund's timeline. "We've got 30 minutes. I'd like to understand the thesis and where the commercial plan stands, share how I'd approach the first 100 days, and agree whether a session with the CEO makes sense. If it doesn't fit, that's fine to say."
""".trim(),
        exercise = Exercise(
            "Write your exact opening (upfront contract) for a first call with a founder in your niche, plus your first three questions.",
            listOf("Upfront contract complete and natural", "Permission to say no", "Questions lead to real pain", "You stay in control without pushing"),
        ),
        template = "discovery",
        sources = listOf("David Sandler — the Sandler selling system (upfront contract)", "Chris Voss — Never Split the Difference"),
        breaks = """
Some buyers find a formal upfront contract scripted, especially senior people who've been sold to many times. Make it conversational and short — the substance (time, purpose, outcomes) matters, not the ritual.

The 70/30 talk ratio is a guide. Some buyers want to hear your view early to judge whether you're worth their time; give a sharp insight, then return to questions.

And 'don't give away the diagnosis' can make you look evasive. Share enough insight to prove competence — one reframe, one benchmark — then explain what the diagnostic adds.
""".trim(),
    ),

    Lesson("clo1", "Discovery that finds the money", 7, """
Discovery is diagnosis. The goal is to understand the problem better than the founder does — and to put a number on it.

Work through layers, like Rackham's SPIN: Situation (facts), Problem (what's not working), Implication (what it causes), Need-payoff (what fixing it is worth).

Situation questions are cheap; ask few. Use your research instead. Problem questions find the pain: "Where does pipeline come from today? What happens when you stop selling personally?" Implication questions make it big: "What does three flat quarters mean for the raise next year?" Need-payoff questions let them say the value out loud: "If marketing produced half the pipeline, what would that change for you?"

The most useful question in fractional sales: "What happens if this isn't fixed in six months?" It turns a marketing complaint into a business cost, and the business cost sets your price.

Chris Voss's tools help when founders are guarded:
- Labels: "It sounds like you've been burned by consultants before."
- Calibrated questions: "How would you know this worked?" "What's making this urgent now?"
- Mirrors: repeat their last few words as a question to get them to expand.

Also map the decision: "Besides you, who'll weigh in? What would they need to see?" And the timeline: "When would you want someone starting?"

Write the recap the same day in their words. A recap that says exactly what they told you is already half a proposal.
""".trim(),
        listOf(
            "Spend your questions on problem, implication and need-payoff.",
            "Put the pain in money before talking price.",
            "Map who decides and by when, then recap in their words.",
        ),
        listOf(
            QA("You've asked about their team and tools for 20 minutes. Which SPIN questions are missing?", "Problem, Implication and Need-payoff — you've stayed in Situation."),
            QA("The founder describes the pain but sounds unhurried. What's the one question that tests urgency?", "\"What happens if this isn't fixed in six months?\""),
            QA("A guarded founder gives one-line answers. Which Voss tools open them up?", "Labels ('It sounds like…'), calibrated how/what questions, and mirrors."),
            QA("You summarise the call in your own polished words. What should the recap use instead?", "Their exact words."),
            QA("After 25 minutes of discovery you know the pain but not who decides or the timeline. What do you ask now?", "'Besides you, who'll weigh in, and what would they need to see?' and 'When would you want someone starting?' — the money and the decision map matter as much as the pain."),
        ),
        example = """
Maya: "Leads are bad, honestly."
You (mirror): "Leads are bad?"
Maya: "Sales says half the demo requests are clinics too small to afford us."
You (implication): "So your three salespeople spend half their week on deals that can't close?"
Maya: "...Yes. Probably."
You (need-payoff): "If that half went to real prospects, what would that do to this quarter?"
Maya: "We'd hit plan."
— You've just found a measurable, fixable problem worth a lot of money, in her words.

Elsewhere — SPIN with Northline's COO: Problem: "How much of paid social goes to people who've bought before?" Implication: "If half the ROAS is re-buying existing customers, what happens when you double spend?" Need-payoff: "If new-customer contribution turned positive, what would doubling spend do for the year?" He did the math out loud and asked for a proposal.
""".trim(),
        exercise = Exercise(
            "For a founder in your niche, write one question for each SPIN layer, plus one label and one calibrated question you'd use if they're guarded.",
            listOf("Questions dig toward money", "Natural, conversational wording", "Good use of labels/calibrated questions", "Implication questions enlarge the pain"),
        ),
        template = "discovery",
        sources = listOf("Neil Rackham — SPIN Selling", "Chris Voss — Never Split the Difference", "Mahan Khalsa — Let's Get Real or Let's Not Play"),
        breaks = """
Heavy questioning frustrates buyers who arrive informed and want a point of view. If they've done their research, shorten discovery, share an insight, and ask fewer, sharper questions.

Voss's techniques (labels, mirrors) feel manipulative when overused or used mechanically. Use them sparingly and genuinely; buyers notice tactics.

And putting a number on the pain is harder in some businesses — non-profits, early-stage companies without baselines. Use proxies (time, risk, a missed milestone) and don't force a precise figure.
""".trim(),
    ),

    Lesson("clo6", "Diagnose live, without giving it away", 5, """
Founders buy from the person who sees their problem most clearly. On the call, you need to show that clarity — without handing over the full solution for free.

The technique: reflect a sharp diagnosis, reveal the shape of the answer, and hold back the plan.

Use the Challenger Sale idea of a commercial insight: a reframe that changes how the founder sees their own problem. "You don't have a lead problem; you have a routing problem — half your demos go to clinics that can't afford you." Reframes like this are what make founders lean in.

Back it with a number from their own data or a benchmark from your experience. "In the funnels I've audited at your stage, the biggest leak is almost never the top."

Then show the shape of the answer, not the steps: "There are three things I'd look at first: who's actually buying, where your best customers came from, and what happens in the first 48 hours after a demo request." That proves competence and creates the itch for the diagnostic.

Blair Enns calls the mistake "free consulting": giving the full prescription before being paid devalues it, and the founder often tries to execute it badly alone.

If they push for answers: "I could guess, but you'd be paying for my guess. The diagnostic is three weeks precisely so we're not guessing."
""".trim(),
        listOf(
            "Offer one reframe of their problem on every call.",
            "Show the shape of the answer, never the full plan.",
            "Turn 'tell me what to do' into the case for the diagnostic.",
        ),
        listOf(
            QA("The founder thinks their problem is 'not enough leads'. What's a commercial insight here?", "A reframe that changes how they see their own problem — e.g. 'you have enough leads; you're losing them in the two days before follow-up.'"),
            QA("You sent a detailed plan after the first call and never heard back. What did Enns call that mistake?", "Free consulting — giving the prescription away before the diagnosis is paid for."),
            QA("'Just tell me what to do.' How do you answer?", "\"I could guess, but you'd be paying for a guess — the diagnostic replaces guessing.\""),
            QA("The prospect asks, 'What would you do about our ads?' on the first call. How much do you share?", "One reframe backed by a number and the three areas you'd examine — the shape of the answer, not the plan."),
        ),
        example = """
Daniel (COO, Northline): "So what would you do about our ads?"
You: "Honestly, I don't think ads are the problem. ROAS fell from 3.1 to 2.2 while your repeat-purchase rate stayed flat — that usually means you're paying to re-acquire your own customers. I'd look at three things: how much paid spend hits existing customers, what your email and SMS do for retention, and which products bring first buyers back. The diagnostic would tell us exactly how much of that $12k agency spend is buying customers you already had."

Elsewhere — a live reframe for a PE-backed company: "You don't have a growth problem first; you have a price realisation problem. You're pocketing about 70% of list on new deals. Before spending more on demand, I'd look at the discount bands, the free implementation and the renewal terms." The CEO asked for the diagnostic in the same call.
""".trim(),
        exercise = Exercise(
            "Take a common problem in your niche. Write the reframe you'd offer on a call, the number or benchmark backing it, and the three areas you'd examine — without the plan.",
            listOf("Reframe genuinely changes perspective", "Backed by a number", "Shape of answer without giving it away", "Creates desire for the diagnostic"),
        ),
        sources = listOf("Matthew Dixon & Brent Adamson — The Challenger Sale", "Blair Enns — The Win Without Pitching Manifesto"),
        breaks = """
Holding back the plan can backfire with buyers who've been burned by consultants hiding behind process. If trust is low, a slightly fuller preview — still not the full plan — can be what wins the deal.

A wrong reframe on a first call is costly. Only offer one when you have evidence from what they've told you or from strong patterns; otherwise frame it as a hypothesis to test.

And 'free consulting' is fine in small doses when it's strategic: a workshop for a VC's portfolio, a teardown that leads to referrals. Give deliberately, not by accident.
""".trim(),
    ),

    Lesson("clo7", "Selling the diagnostic", 4, """
The diagnostic is easier to sell than a retainer because it's a small, safe decision. Your job on the call is to make it the obvious next step.

Position it as risk reduction for them, not a sales tactic for you: "Before either of us commits to months of work, let's make sure we're solving the right problem."

Make it concrete: duration, what you'll do (interviews, data, audit), what they'll get (diagnosis, 90-day plan, board narrative), what you need from them, and the price.

Tie it to their deadline. Maya has a board meeting in seven weeks: "Three weeks of diagnostic means you walk into that board meeting with a diagnosis and a plan instead of a question mark."

Ask for the decision directly: "Would you like to start on the 2nd?" — then stop talking.

If they want the retainer straight away, still recommend the diagnostic as phase one inside it. Skipping diagnosis is how engagements fail in month three.

Credit the fee: many fractionals credit part of the diagnostic fee against the first retainer month if they continue. It removes the "paying twice" objection without discounting.
""".trim(),
        listOf(
            "Frame the diagnostic as risk reduction for them.",
            "Tie it to a real deadline they have.",
            "Ask for a start date, then stay silent.",
        ),
        listOf(
            QA("The founder doesn't see why they should pay for a diagnostic. How do you frame it?", "As risk reduction: make sure we solve the right problem before committing to months of work."),
            QA("'Let's skip the diagnostic and start the retainer.' Your response?", "Make the diagnostic phase one of the retainer."),
            QA("'So I'd pay for the diagnostic and then the retainer?' How do you remove the objection?", "Credit part of the diagnostic fee against the first retainer month."),
            QA("The founder says, 'Why pay for a diagnostic? Just start.' What do you say?", "Frame it as their risk reduction: make sure we solve the right problem before committing to months of work — and offer it as phase one of the retainer, with the fee credited."),
        ),
        example = """
"Here's what I'd suggest. A three-week Pipeline Diagnostic: I interview you, your sales team and six customers, audit the funnel and spend, and give you a diagnosis, a 90-day plan, and the slide for your board meeting on the 14th. It's $6,000, and if you continue with me afterwards, half of it comes off the first month. Would starting Monday the 2nd work?"

Elsewhere — selling a 100-Day Commercial Plan to a PE operating partner: tied to the fund's deadline ("the board approves the VCP in eight weeks"), priced against EBITDA at stake, and closed with "Shall I start on the 3rd with the CEO and CFO interviews?"
""".trim(),
        exercise = Exercise(
            "Write the exact words you'd use to propose your diagnostic to a founder, including a deadline tie-in and the closing question.",
            listOf("Framed as their risk reduction", "Concrete deliverables and price", "Real deadline tie-in", "Clear, confident close"),
        ),
        sources = listOf("Blair Enns — The Win Without Pitching Manifesto (diagnose before prescribing)", "Alan Weiss — Million Dollar Consulting"),
        breaks = """
Some buyers (government, large corporates) can't buy a diagnostic quickly; procurement treats any paid work as a full engagement. Then the diagnostic becomes a scoped first phase in a larger contract.

Crediting the fee helps conversion, but if almost every diagnostic converts, the credit may be unnecessary — test removing it.

And a diagnostic sold too hard becomes a cheap front door clients use for free strategy. Qualify for retainer potential before selling it.
""".trim(),
    ),

    Lesson("clo2", "Proposals that close", 6, """
A proposal shouldn't persuade. If the call went well, it should confirm what you already agreed — in their words — and let them choose an option.

Alan Weiss's structure, adapted:
1. Situation: their problem, in their words from discovery.
2. Objectives: what success looks like.
3. Measures: how you'll both know — numbers.
4. Value: what achieving it is worth to them (they said it on the call).
5. Approach and options: three ways to work together.
6. What you need from them: access, a sponsor, budget for tools or ads.
7. Timing and terms: start date, payment, notice.

Keep it short: two to four pages. Long proposals are read as padding.

Three options do three jobs: the top one anchors the middle; the bottom one catches price-sensitive buyers; and the choice moves the question from "whether" to "which". Make the middle the obvious best value.

Send within 24–48 hours while momentum is high — and never just email it. Book a 20-minute call to walk through it. Unexplained proposals die in inboxes; walked-through proposals get decided.

On that call, ask: "Which option feels closest to what you need?" — then adjust, don't defend.
""".trim(),
        listOf(
            "Write the proposal from their words: situation, objectives, measures, value.",
            "Always three options, with the middle as the clear best value.",
            "Walk through every proposal live within 48 hours.",
        ),
        listOf(
            QA("Your proposal starts with your bio and services. In what order should it go (Weiss)?", "Situation, objectives, measures, value, options, what you need, timing and terms."),
            QA("Why offer three options instead of one price?", "They anchor the middle, catch price-sensitive buyers, and turn 'whether' into 'which'."),
            QA("You emailed the proposal a week after the call. What should you have done?", "Sent it within 48 hours and walked through it live on a call."),
            QA("You emailed a proposal a week ago and hear nothing. What should you have done?", "Booked a 20-minute walkthrough when you agreed to send it — unexplained proposals die in inboxes."),
        ),
        example = """
Situation (Maya's words): "Growth has been flat for three quarters, sales says half the leads are clinics too small to afford us, and the board wants answers in seven weeks."
Objective: marketing-sourced pipeline that fits the ICP.
Measures: qualified demos per month from 12 to 30; pipeline from marketing ≥ 50% by Q3.
Value (her words): "If that half went to real prospects, we'd hit plan."
Options: Diagnostic $6k · Diagnostic + 6-month Growth Lead $9k/mo · Growth Lead + sales alignment $13k/mo.

Elsewhere — a proposal to a PE-backed CEO and operating partner: the Value section was in dollars of EBITDA and enterprise value, not pipeline. Options: 100-Day Commercial Plan $28k · Plan + 6-month Value Creation Lead at $18k/month · Plan + Lead + pricing workstream with finance at $24k/month. The middle option was chosen.
""".trim(),
        exercise = Exercise(
            "Write a proposal outline for a prospect in your niche: situation (their words), objective, two measures, value, three options with prices, and what you need from them.",
            listOf("Uses the client's language", "Measurable objectives", "Three well-designed options", "Inputs from client stated"),
        ),
        template = "proposal",
        sources = listOf("Alan Weiss — Million Dollar Consulting Proposals", "Blair Enns — Pricing Creativity"),
        breaks = """
Three options can confuse a buyer who has already decided what they want. If they've clearly asked for one specific scope, present that with one alternative, not a menu.

In enterprise and public procurement, proposals must follow strict formats and may be scored by people who weren't on the calls. Weiss's structure still helps, but compliance with the format comes first.

And 'walk through it live' isn't always possible across time zones or with busy committees. Record a short video walkthrough as the fallback.
""".trim(),
    ),

    Lesson("clo9", "The price conversation", 5, """
How you say the price matters as much as the number.

Say it plainly, once, and stop. "The retainer is nine thousand a month." No apologies, no justifications, no "but we can adjust". Silence after the number is normal; let them fill it.

Anchor before you price. Remind them of the value and the alternative first: "You said hitting plan this year is worth about a million in revenue, and a full-time CMO would take six months to hire. The retainer is nine thousand a month."

Use options to control the frame. With three prices on the table, the conversation is about which, not whether.

Expect the reaction and don't flinch. "That's more than we expected" is information, not a no. Ask: "Expected compared to what?" Often it's compared with a freelancer or an agency — and you can reframe.

Blair Enns's rule: never let price discussions become a negotiation of your value. If budget is genuinely limited, change the scope, not the price per scope. "We can do it for less — here's what we'd take out."

Practise saying your numbers out loud until they sound boring to you. Hesitation is heard as doubt.
""".trim(),
        listOf(
            "Restate value and the alternative before saying the price.",
            "Say the number once, then stay silent.",
            "Change scope, never the price for the same scope.",
        ),
        listOf(
            QA("You say '\$9,000 a month' and feel the urge to explain. What do you do?", "Stop talking and let them respond."),
            QA("'That's more than we expected.' Your first reply?", "\"Expected compared to what?\""),
            QA("The budget is \$6k, your price \$9k. What does Enns say?", "Reduce the scope, never the price for the same scope."),
            QA("You say your price and the founder goes silent for ten seconds. What do you do?", "Stay silent. Let them respond first — filling the silence with discounts or justifications signals doubt."),
        ),
        example = """
Karim: "Nine thousand is a lot."
You: "It's a real number. Compared to what you were expecting?"
Karim: "We were thinking more like a freelancer."
You: "That makes sense — a freelancer would execute campaigns. What you described is deciding which channel the next million comes from and making your new hire effective. If that's not what you need, a freelancer is the right call and I'll happily recommend one."

Elsewhere — Northline's COO said, "That's more than the agency." The answer: "Compared with the agency, yes. The agency runs ads; I'm deciding whether doubling spend makes you money. On your numbers, re-buying existing customers is costing about $400k a year. Is that the problem you want solved?"
""".trim(),
        exercise = Exercise(
            "Write how you'd say your retainer price to a founder (with value and alternative anchored first), and your answer to \"that's more than we expected\".",
            listOf("Value and alternative anchored first", "Price said plainly", "Calm, curious handling of the reaction", "No discounting"),
        ),
        sources = listOf("Blair Enns — Pricing Creativity", "Jonathan Stark — Hourly Billing Is Nuts"),
        breaks = """
In some cultures, silence after a price is uncomfortable or seen as aggressive; a brief, calm explanation can be more natural. Adapt the style, keep the substance (anchor value, state price, don't discount reflexively).

Scope reduction isn't always possible — sometimes the work genuinely needs the full scope. Then the honest answer is that a smaller budget can't buy the outcome, and walking away is better than under-delivering.

And anchoring on the cost of the problem works only when the buyer agrees on that cost. If they don't believe the number, go back to discovery rather than pushing the price.
""".trim(),
    ),

    Lesson("clo3", "Objections are questions", 6, """
An objection is a question in disguise, usually about risk. Answer the question underneath, not the words on top.

Prepare for the five you'll hear most:
- "Too expensive." Underneath: is it worth it? Compare with the full-time hire and the cost of the problem; offer the diagnostic as a smaller first step.
- "Why not an agency?" Underneath: what's the difference? Agencies execute; you decide what's worth executing, and you hold agencies accountable. Many clients have both.
- "We'll think about it." Underneath: something's unresolved. Ask: "Of course. What would you need to see to feel confident either way?"
- "Bad timing." Underneath: not a priority, or a real constraint. Ask what changes when timing is right, and tie back to their deadline.
- "We tried a consultant; it didn't work." Underneath: will you just deliver a deck? Explain how you work differently: you lead people and own numbers, not slides.

Chris Voss's accusation audit defuses objections before they're raised: "You might be thinking this sounds like another consultant who'll leave you with a deck." Naming it first takes its power away.

Then close clearly. Ask for the decision and a start date out loud. Give a real reason for timing — a board meeting, a launch, your capacity — never fake urgency.
""".trim(),
        listOf(
            "Answer the risk underneath the objection.",
            "Use an accusation audit to name objections before they do.",
            "Always ask for the decision and a start date out loud.",
        ),
        listOf(
            QA("'We need to think about the timing.' What's usually underneath objections like this?", "A question about risk."),
            QA("You suspect the CEO thinks fractionals are part-time and distracted. What's Voss's move?", "An accusation audit: name it first — 'You're probably thinking a part-timer can't be close enough to the business…'"),
            QA("'Why not just hire an agency?' Reframe.", "Agencies execute; you decide what's worth executing and hold them accountable."),
            QA("'We'll think about it.' Your response?", "\"What would you need to see to feel confident either way?\""),
            QA("The prospect says, 'We'll think about it.' What's your response?", "'Of course. What would you need to see to feel confident either way?' — find the unresolved concern instead of leaving with a vague maybe."),
        ),
        example = """
Maya: "We tried a consultant last year — we got a deck and nothing changed."
You: "That's exactly the right worry. Here's the difference: the diagnostic ends with a plan, but if you continue, I'm the one running it — leading your marketer and agency, in your weekly meeting, accountable for the pipeline number. If at the end of three weeks the plan isn't something you'd act on, you don't pay the second half."

Elsewhere — an objection from a PE operating partner: "We've had consultants before; they didn't move EBITDA." Answer: "Fair. That's why the plan is in dollars by VCP line with monthly checkpoints, and the first quick wins are savings you'll see in month two. If they don't show up, you'll know early."
""".trim(),
        exercise = Exercise(
            "Write your answers to two objections you expect most in your niche, and an accusation audit you'd open a proposal call with.",
            listOf("Answers the underlying risk", "Specific, not generic", "Accusation audit is honest and disarming", "Moves toward a decision"),
        ),
        sources = listOf("Chris Voss — Never Split the Difference", "Mahan Khalsa — Let's Get Real or Let's Not Play"),
        breaks = """
Not every objection is a hidden question. Sometimes 'too expensive' really means no budget, and 'bad timing' really means a frozen hiring plan. Accept real constraints gracefully and stay in touch.

Accusation audits can feel manipulative if overdone or insincere. Use one, honestly, when a concern is obvious — not as a script on every call.

And pushing for a decision too early can kill a good deal in a complex organisation. If the buyer genuinely needs internal steps, help them map those steps (a mutual action plan) rather than forcing a yes.
""".trim(),
    ),

    Lesson("clo10", "Negotiate by trading", 5, """
When a founder asks for a lower price, the worst response is a discount for the same scope. It teaches them your price was padded and sets the tone for the whole engagement.

Trade instead. Every concession gets something in return or a change in scope:
- Lower price → fewer days, narrower scope, or a longer commitment.
- Monthly → quarterly prepayment in exchange for a modest reduction.
- Lower fee → a case study, testimonial and referrals (early in your career).
- Lower base → a performance component tied to agreed pipeline or revenue.

Use calibrated questions to find the real constraint: "What budget were you working with?" "How did you arrive at that number?" Often the budget is flexible when the scope is right.

Voss's other tools: say "no" without saying no ("How am I supposed to do that and still deliver what you need?"), and let silence work.

Know your walk-away point before the conversation. Clients signed far below your price tend to be the hardest, least respectful, and first to churn.

End every negotiation by restating the agreement clearly — price, scope, dates — and sending it in writing the same day.
""".trim(),
        listOf(
            "Never give a discount for the same scope — trade something.",
            "Find the real constraint with calibrated questions.",
            "Decide your walk-away point before the call.",
        ),
        listOf(
            QA("The founder asks for 20% off the same scope. What's the core rule?", "Trade concessions; never discount the same scope."),
            QA("What can you trade for a lower price?", "Narrower scope, a longer commitment, prepayment, a case study or referrals, or performance pay."),
            QA("The founder insists on a price you can't accept. How do you say no without saying 'no'?", "\"How am I supposed to do that?\""),
            QA("A founder offers \$5k against your \$10k and says it's the final budget. What's your first move?", "A calibrated question: 'How did you land on five?' — find the real constraint, then trade scope, term or structure. Never the same scope for half the price."),
        ),
        example = """
Karim: "Could you do four thousand?"
You: "How did you land on four?"
Karim: "That's what we budgeted, honestly. Maybe seven at a stretch."
You: "Seven I can work with if we narrow it: one day a week, I own strategy and lead your new hire, and you prepay the quarter. Or nine with the full scope we discussed. Which fits better?"

Elsewhere — trading with enterprise procurement (see the Spar procurement role-play): a 30% discount request became 6% off in exchange for a three-year term, a phased rollout over two quarters, net-60 payment instead of net-120, and a price lock. Total contract value rose; annual price barely moved.
""".trim(),
        exercise = Exercise(
            "A founder offers half your retainer price. Write your response: a calibrated question, then two trade options with clear scope changes.",
            listOf("Doesn't cave", "Finds the real constraint", "Trades are coherent", "Relationship stays warm"),
        ),
        sources = listOf("Chris Voss — Never Split the Difference", "Blair Enns — Pricing Creativity"),
        breaks = """
Performance components look like trades but can create disputes when attribution is unclear or the client controls key levers (pricing, sales). Use them only with clean data and precise terms (Scaling track).

Sometimes walking away is the right negotiation outcome, but early in your practice the opportunity cost of an empty month is real. Know your walk-away point and your cash position honestly before the call.

And negotiation styles vary across cultures: some expect several rounds and would find an immediate firm answer rude. Build room for the process without giving up the principle of trading.
""".trim(),
    ),

    Lesson("clo11", "Stalled deals", 5, """
Most lost fractional deals aren't lost to a competitor. They're lost to indecision — the founder stays with the status quo.

Matthew Dixon and Ted McKenna's research behind The JOLT Effect found that indecision, not preference for a competitor, kills a large share of deals — driven by fear of making the wrong choice. Their JOLT method:
- Judge the indecision: is it a value problem (not convinced) or a fear problem (convinced but scared)?
- Offer your recommendation: don't add more options; tell them what you'd do.
- Limit the exploration: stop sending more information; it increases doubt.
- Take risk off the table: a smaller first step, a clear exit, a guarantee.

Signs of a stall: meetings get pushed, replies get shorter, "let me loop in…" without dates.

Revive with a "no-oriented" question (Voss): "Have you given up on fixing pipeline this quarter?" It's easy to answer and usually gets a real reply.

Or offer a graceful close: "It sounds like this isn't a priority right now, which is completely fine — should I close the file for now?" People reply to avoid losing options.

Never chase with "just checking in". Every follow-up should carry something new: a relevant insight, a change in their market, a smaller first step.
""".trim(),
        listOf(
            "Diagnose stalls as value or fear, then act accordingly.",
            "Give a recommendation, not more options or information.",
            "Revive with a no-oriented question or a graceful close.",
        ),
        listOf(
            QA("A deal stalls after a great call, and no competitor is involved. What's usually killing it?", "Indecision — fear of choosing wrong."),
            QA("The buyer keeps asking for more case studies and options. Which JOLT steps apply?", "Judge the indecision, Offer a recommendation, Limit exploration, Take risk off the table."),
            QA("Three weeks of silence. What's a no-oriented question to revive the deal?", "\"Have you given up on fixing pipeline this quarter?\""),
            QA("A deal has stalled for three weeks after a great proposal call. Value problem or fear problem — how do you tell?", "Ask: if they're unconvinced (value), they'll question outcomes and fit; if they're convinced but scared (fear), they'll ask about risk, timing and what happens if it fails. Fear needs a recommendation and risk removed, not more information."),
        ),
        example = """
Two weeks after the proposal, Maya has gone quiet.
"Hi Maya — have you given up on fixing the lead quality before the board meeting? If so, no problem at all. If not, I'd suggest we start with just the first week — the customer interviews — and you decide on the rest after you've seen what they say."

Elsewhere — a stalled enterprise deal: the champion went quiet after security review. A no-oriented question to the champion — "Has the security review killed this for now?" — got a same-day reply: IT needed one more document. The mutual action plan was updated with an owner on both sides; signed two weeks later.
""".trim(),
        exercise = Exercise(
            "A founder has gone quiet for two weeks after your proposal. Write your message using JOLT and a no-oriented question.",
            listOf("Diagnoses value vs fear", "Clear recommendation", "Risk removed", "Easy to answer"),
        ),
        sources = listOf("Matthew Dixon & Ted McKenna — The JOLT Effect", "Chris Voss — Never Split the Difference"),
        breaks = """
Graceful-close messages ('should I close the file?') work once. Used repeatedly or too early, they feel manipulative. Keep them for genuine stalls.

Some stalls are real external events: budget freezes, reorganisations, a key person leaving. No technique fixes those; stay useful and patient.

And JOLT's advice to 'limit exploration' assumes the buyer has enough information. If they're stuck because they genuinely lack a fact they need, give it — and only it.
""".trim(),
    ),

    Lesson("clo12", "From yes to kickoff", 4, """
A yes isn't a client until it's signed, paid and started. The gap between them is where deals die and first impressions are made.

Within 24 hours of the yes, send: the agreement (scope, price, term, notice, confidentiality), the first invoice, and a kickoff plan with dates.

Keep the contract simple: scope and responsibilities, fees and payment terms (monthly in advance is standard for retainers), term and notice period (often 30 days after an initial period), confidentiality, IP, and what happens at the end.

Collect what you need before day one: access to analytics, CRM, ad accounts, past reports, a list of people to interview, and a named internal sponsor.

The kickoff meeting sets the tone. Agree the goals and measures, the weekly cadence, how decisions get made, and what the first two weeks look like. Then deliver something tangible in the first week — an early observation, a quick fix, a killed waste — to prove the decision was right.

Record the baseline numbers now. Everything you'll claim later depends on them.

Finally, send a short "what to expect" note to the team you'll lead. A fractional who arrives without the team knowing why creates resistance from day one.
""".trim(),
        listOf(
            "Agreement, invoice and kickoff plan within 24 hours of the yes.",
            "Collect access and record the baseline before day one.",
            "Deliver something tangible in week one.",
        ),
        listOf(
            QA("The founder just said yes on a call. What goes out within 24 hours?", "The agreement, the first invoice, and a kickoff plan with dates."),
            QA("A client wants to pay at the end of each month with no notice period. What's standard?", "Monthly in advance, with a notice period."),
            QA("Why record the baseline at kickoff, even if it's embarrassing?", "Every result you claim later depends on it."),
            QA("The client signed but access to data and people isn't arriving. What should you have done?", "Listed every access and person needed in the kickoff plan, sent with the agreement within 24 hours, with a named internal sponsor to unblock it before day one."),
        ),
        example = """
Kickoff agenda (60 min): goals and measures (10) · baseline numbers (10) · the team and who decides what (10) · interview list and access (10) · weekly rhythm (5) · first two weeks (10) · questions (5).
Week-one win: you find that 31% of demo requests are below the price threshold and propose a qualifying field on the form — live by Friday.

Elsewhere — kickoff with a PE-backed company: the checklist included the fund's reporting calendar, the VCP document, the CFO's definitions for EBITDA and bookings, and the data room from the acquisition (it often contains the best customer and channel data the company has).
""".trim(),
        exercise = Exercise(
            "Write your kickoff checklist for a new client in your niche: documents, access needed, baseline numbers to record, and your planned week-one win.",
            listOf("Complete and practical", "Right baseline metrics", "Credible week-one win", "Clear cadence and ownership"),
        ),
        sources = listOf("Alan Weiss — Million Dollar Consulting"),
        breaks = """
Some clients take weeks to sign, then expect you to start immediately. Agree a start date that allows access to be ready; starting without access wastes your first month.

Contracts vary by country and company; a large company's paper may override your simple terms. Read their terms carefully (liability, IP, payment) — and get legal review for anything unusual.

And week-one wins must be real, not theatre. A 'quick win' that later turns out wrong costs more trust than it gained.
""".trim(),
    ),
))
