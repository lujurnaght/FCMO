package com.lujurnaght.fractionalcmo

/** Track: Selling & closing. From first call to signed retainer. */
val CLOSING = Track("closing", "Selling & closing", "Qualify, diagnose, propose, negotiate, sign.", listOf(

    Lesson("clo4", "Qualify fast, disqualify faster", 7, """
Your scarcest resource is selling time. The best closers spend it only on deals that can close, and they say no early and kindly to the rest.

Mahan Khalsa's principle: "no" is a fine answer — "maybe" is the expensive one. A quick no frees you; a long maybe eats weeks.

Qualify on four things, in your first conversation:
- Pain: is there a real, felt problem — not just curiosity? Ask what happens if nothing changes.
- Fit: are they inside your niche and at a stage where a fractional makes sense? Pre-product-market-fit companies usually need a founder doing sales, not a CMO.
- Power: who decides, who influences, who signs? At this stage it's usually the CEO; with PE-backed companies, the operating partner matters.
- Means: can they pay? Ask directly: "Have you set aside budget for this, or would this be new money?" Founders respect the question.

Red flags: they want strategy and execution for the price of a junior; they've churned through several marketers in a year; they won't give you access to data or customers; the founder "wants marketing" but can't say what success looks like.

Disqualifying isn't rude. "Honestly, I don't think I'm the right fit yet — at your stage I'd spend the money on you selling yourself and a proper customer-research sprint first" builds enormous trust, and those founders come back later — or refer you.
""".trim(),
        listOf(
            "Qualify every lead on pain, fit, power and means in call one.",
            "Ask about budget directly and early.",
            "Disqualify generously — with advice — when it's not a fit.",
        ),
        listOf(
            QA("A prospect has been 'very interested' for three months but never commits. What does Khalsa say about this?", "'No' is a fine answer; 'maybe' is the expensive one — push for a clear decision or close the file."),
            QA("Ten minutes into a call, the founder has a real pain. What else must you find out before you spend time on a proposal?", "Fit (can you solve it?), power (who decides, and are they involved?) and means (can they pay, and is there budget now?). Pain without power and means is a pleasant conversation, not an opportunity."),
            QA("The prospect wants strategy plus execution for a junior's salary, has churned three marketers in two years, and won't share data. Disqualify or reframe?", "Disqualify, kindly. Each flag alone could be reframed; together they predict a failed engagement and a damaged reference. Offer advice and leave the door open."),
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
        withAi = """
AI can research a prospect before the call and summarise likely pain, fit and decision-makers. Use it to prepare better questions; qualification itself happens in conversation, where you hear hesitation, politics and urgency.
""".trim(),
        deeper = """
Qualifying in practice, step by step.

Before the call: check fit from public information (size, stage, industry, signs of the problem). If they're clearly outside your niche or can't afford you, decide whether the call is worth taking.

During discovery, gather evidence for each of the four:
- Pain: what's broken, what it costs, what happens if it continues. Without real pain, there's no urgency.
- Fit: are they your kind of client — niche, stage, problem you solve well, willingness to share data and give authority?
- Power: who decides, who influences, who signs? Is the person you're talking to able to buy?
- Means: is there a budget, or can one be found if the case is strong? What are they comparing you with?

Score and decide: after the call, rate each from 1 to 3. If any is a 1, either resolve it in a follow-up or disqualify. A clear no is a success — it saves both sides time.

How to disqualify gracefully: be honest about why ('I don't think I'm the right fit for where you are'), offer something useful (a resource, a referral to someone better suited, advice on what to do first), and leave the door open for later.

Keeping your forecast honest: only count opportunities with confirmed pain, fit and power, and a next step on the calendar. 'Maybes' go into nurture, not your pipeline numbers.

Common mistakes: taking every call; avoiding the budget question; ignoring red flags because you need the work; and confusing interest with intent.
""".trim(),
        breaks = """
Disqualifying fast is right when your pipeline is healthy. When you're new and have few conversations, a 'maybe' can be worth nurturing — just keep it out of your forecast and limit the time you give it.

Asking about budget directly works with founders. In larger organisations, budget may not exist yet for something new; ask about the cost of the problem and the decision process instead, and help them build the case.

And some red flags are context: a company that churned through marketers may have had bad hires, not a bad CEO. Ask what happened and listen before deciding.
""".trim(),
    ),

    Lesson("clo5", "Run the first call like a pro", 7, """
The first two minutes decide who leads the call. If you don't set the frame, the founder will — usually as "so, tell me about yourself", which turns you into a vendor pitching.

Open with an upfront contract (from the Sandler system): agree time, purpose, agenda, and the possible outcomes.

"We've got 45 minutes — still good? I'd like to understand what's going on with growth, share how I'd think about it, and at the end we can decide together whether a next step makes sense. If it doesn't, it's completely fine to say so. Sound fair?"

That last line matters: giving them permission to say no lowers their guard and makes a real yes more likely.

Then ask, don't pitch. Your credibility comes from the quality of your questions, not from your slides. Aim to talk less than half the time — Gong's call analyses found top performers talking around 43% — and spend your share on questions and going deeper on their answers.

Take notes in their exact words — you'll reuse them in the recap and proposal.

Close the call with a clear next step and a date, even if the step is small: "I'll send a recap today; let's book 45 minutes on Thursday with your head of sales to look at the funnel."

Avoid: presenting a deck, listing services, giving away your full diagnosis on the call (show you can see the problem; save the plan for the paid work).
""".trim(),
        listOf(
            "Open every call with an upfront contract: time, purpose, agenda, outcomes.",
            "Talk under half the time, ask then go deeper, and write down their exact words.",
            "End with a dated next step.",
        ),
        listOf(
            QA("The call starts with small talk and no agenda. What upfront contract should you set?", "Time, purpose, agenda and the possible outcomes — including no."),
            QA("You tell a prospect at the start that 'no' is a perfectly good outcome. Your colleague says that's weak selling. Why do it?", "It lowers their guard, so they tell you the truth — and it makes a real yes more likely and a polite maybe less likely. Maybes cost you more than nos."),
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
        withAi = """
Prospects often arrive having asked an assistant about you, your approach and even your likely fee. Ask early: 'What have you read or heard about how I work?' It surfaces assumptions — sometimes wrong ones — before they become objections.
""".trim(),
        deeper = """
Running the first call, minute by minute (30–45 minutes).

0–3: upfront contract. Thank them, confirm time, state your purpose ('understand your situation and see whether I can help'), propose the agenda (their situation, your questions, how you work, next steps), and the possible outcomes including no.
3–25: discovery. Open with 'What made you reach out now?' then follow the pain: what's happening, why, what it costs, what they've tried, what happens if it continues, who else is involved. Use SPIN and Voss techniques from the next lessons. Take notes in their words.
25–32: recap and reframe. Summarise their situation in their words; check you've got it right. Offer one insight or reframe that shows you see the problem clearly.
32–40: how you work. Briefly explain your approach (usually the diagnostic as a first step), what it produces and what it costs, or that you'll send a proposal.
40–45: next step. Agree a concrete next step with a date: a proposal walkthrough, a meeting with the other decision-maker, or a polite close if it's not a fit.

Preparing: research the company and the person; prepare three hypotheses about their problem; prepare the questions you'll ask; know your price and options.

After the call: send a recap within 24 hours, in their words, with the next step. Update your CRM. Note what you learned about the niche.

Common mistakes: talking about yourself first; pitching before understanding; no agenda; ending without a next step; and giving away a full plan.
""".trim(),
        breaks = """
Some buyers find a formal upfront contract scripted, especially senior people who've been sold to many times. Make it conversational and short — the substance (time, purpose, outcomes) matters, not the ritual.

The 70/30 talk ratio is a guide. Some buyers want to hear your view early to judge whether you're worth their time; give a sharp insight, then return to questions.

And 'don't give away the diagnosis' can make you look evasive. Share enough insight to prove competence — one reframe, one benchmark — then explain what the diagnostic adds.

An alternative structure some fractionals use well: a short first call (about 20 minutes) purely to decide whether you want to work together — no pitch, no price — followed by a longer second call where you ask deep questions and then hand over to the prospect to ask theirs, letting them raise price and start date themselves. It signals that you're selective rather than needy, and it works best when you have strong inbound demand and proof. With cold or early-stage pipelines, it can come across as passive; a clear upfront contract and a direct next step usually convert better.
""".trim(),
    ),

    Lesson("clo1", "Discovery that finds the money", 9, """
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
            QA("You end the call by summarising their situation in your own polished consulting language. What's lost, and what should you do?", "Their ownership of the problem. Play it back in their exact words — 'you said the spreadsheet broke the week you opened the second room' — so they hear their own pain, and reuse those words in the proposal."),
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
        withAi = """
AI notetakers make discovery easier to capture — get the prospect's consent before recording, and say what the recording is for. Then don't let the summary replace your attention: the moment that matters is the pause before they answer 'what happens if this isn't fixed?'.
""".trim(),
        deeper = """
A discovery question bank, by purpose.

Opening: 'What made you reach out now?' 'What would make this conversation worthwhile for you?'
Situation (keep brief, research beforehand): 'How is pipeline generated today?' 'Who's on the marketing team, and which agencies do you use?'
Problem: 'What's not working the way you'd like?' 'Where does it break down — leads, conversion, follow-up?' 'What have you tried?'
Implication: 'What does that cost you each quarter?' 'How does it affect the raise / the board / the sales team?' 'What happens if it's the same in six months?'
Need-payoff: 'If pipeline doubled from the right customers, what would that change?' 'What would success look like in a year?'
Decision: 'Besides you, who'll be involved in deciding?' 'How have you made decisions like this before?' 'What's your timeline?' 'Have you set aside a budget, or would we need to build the case?'

Voss techniques in practice:
- Labels: 'It sounds like you've been burned by marketing hires before.' Then pause.
- Mirrors: repeat the last few words as a question ('…the board's losing patience?') to invite more.
- Calibrated questions: 'How would you like this to work?' 'What's the biggest obstacle?'

Listening: let silences run; follow up on emotional words ('frustrated', 'embarrassing'); write down exact phrases you'll use in the recap and proposal.

The recap: 'Let me make sure I've understood. Pipeline flattened after the founder stopped selling full-time; leads come mostly from referrals; your first marketer left after eight months; and the board wants a plan before the next raise. Did I miss anything?' Getting a 'that's right' is the goal.

Common mistakes: too many situation questions; leading questions; moving to solutions too early; skipping the decision process; and recapping in your own jargon.
""".trim(),
        breaks = """
Heavy questioning frustrates buyers who arrive informed and want a point of view. If they've done their research, shorten discovery, share an insight, and ask fewer, sharper questions.

Voss's techniques (labels, mirrors) feel manipulative when overused or used mechanically. Use them sparingly and genuinely; buyers notice tactics.

And putting a number on the pain is harder in some businesses — non-profits, early-stage companies without baselines. Use proxies (time, risk, a missed milestone) and don't force a precise figure.
""".trim(),
    ),

    Lesson("clo6", "Diagnose live, without giving it away", 7, """
Founders buy from the person who sees their problem most clearly. On the call, you need to show that clarity — without handing over the full solution for free.

The technique: reflect a sharp diagnosis, reveal the shape of the answer, and hold back the plan.

Use the Challenger Sale idea of a commercial insight: a reframe that changes how the founder sees their own problem. "You don't have a lead problem; you have a routing problem — half your demos go to clinics that can't afford you." Reframes like this are what make founders lean in.

Back it with a number from their own data or a benchmark from your experience. "In the funnels I've audited at your stage, the biggest leak is almost never the top."

Then show the shape of the answer, not the steps: "There are three things I'd look at first: who's actually buying, where your best customers came from, and what happens in the first 48 hours after a demo request." That proves competence and creates the itch for the diagnostic.

Blair Enns's Win Without Pitching Manifesto puts it as a rule: don't solve the client's problem before they've engaged you. Giving the full prescription free devalues it, and the founder often tries to execute it badly alone.

If they push for answers: "I could guess, but you'd be paying for my guess. The diagnostic is three weeks precisely so we're not guessing."
""".trim(),
        listOf(
            "Offer one reframe of their problem on every call.",
            "Show the shape of the answer, never the full plan.",
            "Turn 'tell me what to do' into the case for the diagnostic.",
        ),
        listOf(
            QA("The founder thinks their problem is 'not enough leads'. What's a commercial insight here?", "A reframe that changes how they see their own problem — e.g. 'you have enough leads; you're losing them in the two days before follow-up.'"),
            QA("After a great first call you send a detailed six-page plan. Silence. What happened?", "You solved the problem before being engaged — Enns's rule broken. They either tried it themselves or no longer feel they need you. Next time, share one reframe and the areas you'd examine, and keep the prescription for paid work."),
            QA("The founder says 'just tell me what to do'. How do you answer without sounding evasive?", "Give one honest hypothesis with the number behind it, then: 'I could guess at the rest, but you'd be paying for a guess — three weeks of diagnosis replaces guessing with a plan we can both defend.'"),
            QA("The prospect asks, 'What would you do about our ads?' on the first call. How much do you share?", "One reframe backed by a number and the three areas you'd examine — the shape of the answer, not the plan."),
        ),
        example = """
Daniel (COO, Northline): "So what would you do about our ads?"
You: "Honestly, I don't think ads are the problem. Revenue is up 4% while paid social spend rose 38% — that gap usually means the ads are increasingly reaching people who'd have bought anyway, including your own customers. I'd look at three things: what share of Meta-attributed purchases come from returning customers, what your email and SMS do for retention, and which products bring first buyers back. The diagnostic would tell us how much of your paid social budget is buying customers you already had."

Elsewhere — a live reframe for a PE-backed company: "You don't have a growth problem first; you have a price realisation problem. You're pocketing about 70% of list on new deals. Before spending more on demand, I'd look at the discount bands, the free implementation and the renewal terms." The CEO asked for the diagnostic in the same call.
""".trim(),
        exercise = Exercise(
            "Take a common problem in your niche. Write the reframe you'd offer on a call, the number or benchmark backing it, and the three areas you'd examine — without the plan.",
            listOf("Reframe genuinely changes perspective", "Backed by a number", "Shape of answer without giving it away", "Creates desire for the diagnostic"),
        ),
        sources = listOf("Matthew Dixon & Brent Adamson — The Challenger Sale", "Blair Enns — The Win Without Pitching Manifesto"),
        withAi = """
Prospects can now get a generic marketing plan for free in a minute. A commercial insight has to be something an assistant couldn't produce from public information: a pattern from your benchmarks, a number from their own funnel, a failure you've seen in companies just like theirs.
""".trim(),
        deeper = """
Developing commercial insights for your niche.

What makes a good insight: it's true (backed by evidence or strong patterns), surprising to the buyer, relevant to their situation, and it points toward a different approach — one you happen to be good at.

Where they come from: patterns across clients ('companies at this stage usually lose most pipeline between demo request and first call'); benchmarks from your work; research and data in your niche; and the gap between what buyers believe and what evidence shows.

Building a set: write five to ten insights for your niche, each with the evidence and a question that lets the buyer check it in their own business ('How long does a demo request wait before someone calls?'). Use them in content, outreach, first calls and proposals.

Using them in a call: after discovery, offer the most relevant insight as a reframe: 'Can I share a pattern I see a lot? …' Let the buyer test it against their situation. If it lands, they'll want to know how to fix it — which is where the diagnostic comes in.

Giving enough, not too much: show you understand the problem and its likely causes; don't hand over the full diagnosis and plan. The line: insight and direction are free; the specific analysis and plan for their company are the paid work.

When a buyer pushes for free work: acknowledge the request, explain what the diagnostic provides that a guess can't, and offer a small, clearly scoped paid first step.

Common mistakes: insights that are just opinions; delivering insights as lectures; giving away detailed plans in proposals; and refusing to share any thinking, which makes you look like you have none.
""".trim(),
        breaks = """
Holding back the plan can backfire with buyers who've been burned by consultants hiding behind process. If trust is low, a slightly fuller preview — still not the full plan — can be what wins the deal.

A wrong reframe on a first call is costly. Only offer one when you have evidence from what they've told you or from strong patterns; otherwise frame it as a hypothesis to test.

And 'free consulting' is fine in small doses when it's strategic: a workshop for a VC's portfolio, a teardown that leads to referrals. Give deliberately, not by accident.
""".trim(),
    ),

    Lesson("clo13", "Bake-offs, RFPs and requests for free plans", 8, """
Sooner or later a good prospect will say: "We're talking to two other fractionals. Could you each send us a 90-day plan?" Or a PE-backed company will send a request for proposal. Or the leadership team will ask you to "come and present your approach". How you respond decides your margin and your positioning for years.

Why free plans are a bad trade for both sides:
- A plan written without diagnosis is a guess. The prospect judges guesses on polish, not accuracy — so the most confident guess wins, not the best operator.
- Your thinking is the product. Give it away in a pitch and the prospect may simply use it, or hand it to a cheaper executor.
- It trains the market to expect free work, and it costs you days you could spend on paying clients or real prospects.

Blair Enns's position in The Win Without Pitching Manifesto is the professional's default: no free strategy. That doesn't mean refusing to compete. It means competing on terms that show how you work.

What to offer instead:
- A short conversation with the decision-makers, where you ask the questions you'd ask in week one. The quality of your questions is the best demonstration you can give.
- Evidence from similar work: a case study with numbers, a reference call with a client who had the same problem, your benchmark data on companies like theirs.
- A paid first step: the diagnostic. "I won't guess at your plan, but in three weeks I can give you one we'd both defend — and if you choose someone else to run it, it's yours to keep."
- If you must show thinking: one reframe and the three areas you'd examine, never the prescription.

Formal RFPs. Qualify them hard. Ask: Who wrote the requirements, and can I speak to them? How many firms are invited? Is there an incumbent? How will the decision be made, and by whom? An RFP with no access to the people deciding, five or more bidders and a favoured incumbent is usually a price-comparison exercise you'll lose. Answer the ones where you've spoken to the buyer before it was issued, or where the requirements clearly fit your niche — and decline the rest politely.

When an AI agent runs the process. Procurement teams increasingly use AI to issue questionnaires, compare responses and even negotiate. Make your response easy to parse accurately: answer each requirement directly, state prices and terms plainly, and attach proof the agent can check (references, case studies with numbers). But insist on a human conversation before the decision: a fractional CMO is a judgment hire, and you shouldn't be chosen — or rejected — by a scoring sheet alone.

When to walk away: the buyer won't let you speak to decision-makers; they want a full plan free; the lowest price clearly wins; or they've already chosen and need comparison quotes. Saying "I don't think I'm the right fit for this process" is a strong position, and buyers often come back.
""".trim(),
        listOf(
            "Never write a free plan; demonstrate your thinking through questions, proof and a paid diagnostic.",
            "Qualify every RFP: access to deciders, number of bidders, incumbent, decision process.",
            "Make AI-run processes easy to parse, but insist on a human conversation before the decision.",
        ),
        listOf(
            QA("A founder asks you and two other fractionals to each send a 90-day plan, free, by Friday. What do you reply?", "Decline the free plan and offer a better test: an hour with the leadership team where you ask the questions you'd ask in week one, a reference call with a similar client, and a paid three-week diagnostic that produces a plan they keep either way."),
            QA("An RFP arrives from a PE-backed company: seven bidders, no contact allowed before submission, and a scoring matrix weighted 50% on price. Bid?", "Usually not. No access to the people deciding, seven bidders and a price-heavy matrix make it a comparison exercise. Decline politely, ask to be considered for future work, and send a relevant case study to the operating partner."),
            QA("The leadership team asks you to 'present your approach' for an hour. How do you use the time?", "Make it a working session, not a pitch: ten minutes on how you work and proof, then forty minutes of diagnostic questions with them, ending with what you'd examine in the paid diagnostic. They see your thinking without getting the prescription."),
            QA("A procurement AI sends a 60-question questionnaire and says a shortlist will be generated automatically. What do you do?", "Answer precisely and parseably — direct answers, plain prices and terms, checkable proof — and ask, in the response and through any human contact you have, for a conversation with the decision-maker before the shortlist is final. Don't let a scoring sheet be the only judge of a judgment hire."),
            QA("You lost a bake-off to a fractional who sent a 20-page free plan. The founder calls three months later: 'it isn't working'. What do you do?", "Don't gloat or critique the other plan. Offer the diagnostic: 'Let's find out why before changing direction again.' Lost bake-offs often come back once the guess meets reality."),
        ),
        example = """
A request from a clinic-software company: "We're seeing three fractionals. Please send your 90-day plan and fee by Friday."

Reply: "Thanks for thinking of me. I don't write plans before I've diagnosed the problem — a plan built on guesses would be the wrong thing to judge any of us on. Here's what I'd suggest instead: an hour on Thursday with you and your head of sales, where I'll ask the questions I'd ask in week one; a call with Maya at ShiftWell, who had the same stall last year; and, if it feels right, a three-week diagnostic for $6,000 that gives you a plan you keep whoever runs it."

Outcome: one competitor sent a polished 18-page plan; the other declined. The founder took the Thursday session, said the questions about win rate by clinic size were "the first time anyone asked the right thing", and bought the diagnostic. It converted to a retainer.

Elsewhere — an RFP from a PE-backed services firm with five bidders and no access to the CEO. The fractional declined with a short note and a relevant case study to the operating partner. Four months later the operating partner called directly about a different portfolio company.
""".trim(),
        exercise = Exercise(
            "A good prospect asks you and two others for a free 90-day plan. Write your reply (under 150 words): how you decline the free plan, what you offer instead, and the paid first step. Then list your four questions for qualifying any RFP.",
            listOf("Declines without losing the prospect", "Offers a stronger demonstration of thinking", "Clear paid next step", "Sharp RFP qualification questions"),
        ),
        template = "proposal",
        sources = listOf("Blair Enns — The Win Without Pitching Manifesto", "David C. Baker — The Business of Expertise", "Alan Weiss — Million Dollar Consulting"),
        withAi = """
Expect more procurement run by AI: questionnaires issued, answers scored and shortlists drafted automatically. Keep an up-to-date answer library — your method, case studies with numbers, terms, insurance, data and AI-use policies — so you can respond accurately in an hour, and use an agent to draft the first pass. Then spend your effort on getting a human conversation with whoever decides.
""".trim(),
        checked = "2026-12-12",
        breaks = """
In some markets — government, large enterprises, regulated sectors — formal tenders are the only way in, and declining them means never working there. If that's your niche, learn the process properly: pre-tender relationships, compliance with every requirement, and pricing that survives a scoring matrix.

Early in your practice, when you have little proof, a short paid or unpaid working session can be the best way to show your thinking. Keep it bounded — a session, not a plan — and stop once you have case studies.

And occasionally a free plan does win a great client. That isn't a reason to make it your method: count the free plans that didn't.
""".trim(),
    ),

    Lesson("clo7", "Selling the diagnostic", 6, """
The diagnostic is easier to sell than a retainer because it's a small, safe decision. Your job on the call is to make it the obvious next step.

Position it as risk reduction for them, not a sales tactic for you: "Before either of us commits to months of work, let's make sure we're solving the right problem."

Make it concrete: duration, what you'll do (interviews, data, audit), what they'll get (diagnosis, 90-day plan, board narrative), what you need from them, and the price.

Tie it to their deadline. Maya has a board meeting in seven weeks: "Three weeks of diagnostic means you walk into that board meeting with a diagnosis and a plan instead of a question mark."

Ask for the decision directly: "Would you like to start on the 2nd?" — then stop talking.

If they want the retainer straight away, still recommend the diagnostic as phase one inside it. Skipping diagnosis is how engagements fail in month three.

Credit the fee: many fractionals credit part of the diagnostic fee against the first retainer month if the client continues within 30 days. Be honest with yourself that it is a discount — a $3k credit on a $9k first month is a third off — but one given only in exchange for a commitment, not a cut to your price for the same scope. Don't combine it with a money-back guarantee on the same diagnostic: together they make the cheapest outcome for the client "say it wasn't useful".
""".trim(),
        listOf(
            "Frame the diagnostic as risk reduction for them.",
            "Tie it to a real deadline they have.",
            "Ask for a start date, then stay silent.",
        ),
        listOf(
            QA("The founder doesn't see why they should pay for a diagnostic. How do you frame it?", "As risk reduction: make sure we solve the right problem before committing to months of work."),
            QA("'Let's skip the diagnostic and start the retainer.' When do you agree, and when don't you?", "Agree to fold it in as phase one of the retainer when the problem is unclear — so the first three weeks are diagnosis either way. Skip it only when the need is already clear, such as an interim role covering a departed leader."),
            QA("'So I'd pay \$6k for the diagnostic and then \$9k a month on top?' How do you answer, honestly?", "Offer to credit half the diagnostic against the first month if they continue within 30 days — and be clear it's a commitment-for-credit trade, not a cut to your price. Don't stack it with a money-back guarantee."),
        ),
        example = """
"Here's what I'd suggest. A three-week Pipeline Diagnostic: I interview you, your sales team and six customers, audit the funnel and spend, and give you a diagnosis, a 90-day plan, and the slide for your board meeting on the 14th. It's $6,000, and if you continue with me within 30 days, half of it comes off the first month. Would starting Monday the 2nd work?"

Elsewhere — selling a 100-Day Commercial Plan to a PE operating partner: tied to the fund's deadline ("the board approves the VCP in eight weeks"), priced against EBITDA at stake, and closed with "Shall I start on the 3rd with the CEO and CFO interviews?"
""".trim(),
        exercise = Exercise(
            "Write the exact words you'd use to propose your diagnostic to a founder, including a deadline tie-in and the closing question.",
            listOf("Framed as their risk reduction", "Concrete deliverables and price", "Real deadline tie-in", "Clear, confident close"),
        ),
        sources = listOf("Blair Enns — The Win Without Pitching Manifesto (diagnose before prescribing)", "Alan Weiss — Million Dollar Consulting"),
        withAi = """
Some prospects will ask why they need a paid diagnostic when an AI can analyse their data. The answer: the diagnostic's value is judgment, interviews, politics and accountability for the plan — and you use AI to make it faster and more thorough.
""".trim(),
        deeper = """
Selling the diagnostic, step by step.

1. Earn it in discovery: the buyer should already feel that the problem is real, costly and not fully understood.
2. Frame it as the safest next step: 'Before you commit to months of work or a hire, let's make sure we're solving the right problem. In three weeks, you'll know where pipeline really comes from, what's being wasted, and the three bets I'd make.'
3. Make it concrete: name, timeline, what you'll need from them, what they'll receive (diagnosis, plan, board slide), price.
4. Remove obstacles: credit part of the fee against the retainer; offer to start on a specific date; keep paperwork simple.
5. Close with a direct question: 'Would it make sense to start on the 3rd?'

Handling common pushback:
- 'We already know the problem.' → 'Then the diagnostic will confirm it quickly and give you a plan with numbers the board can check.'
- 'Too expensive for a report.' → 'It's not a report — it's the plan you'll run for the next quarter, built on your data. Compared with three months of misdirected spend or a wrong hire, it's the cheapest part of the decision.'
- 'Can we do a smaller version?' → offer a reduced scope (fewer interviews, one segment) at a lower price, never the same scope cheaper.

The readout as a sales moment: present findings to the decision-makers, propose the 90-day plan, and present the retainer as the way to run it. Many diagnostics convert in the readout meeting itself.

Common mistakes: making the diagnostic too cheap (it signals low value); too long; vague deliverables; and not proposing the retainer at the end.
""".trim(),
        breaks = """
Some buyers (government, large corporates) can't buy a diagnostic quickly; procurement treats any paid work as a full engagement. Then the diagnostic becomes a scoped first phase in a larger contract.

Crediting the fee helps conversion, but if almost every diagnostic converts, the credit may be unnecessary — test removing it.

And a diagnostic sold too hard becomes a cheap front door clients use for free strategy. Qualify for retainer potential before selling it.
""".trim(),
    ),

    Lesson("clo2", "Proposals that close", 8, """
A proposal shouldn't persuade. If the call went well, it should confirm what you already agreed — in their words — and let them choose an option.

Alan Weiss's structure, adapted:
1. Situation: their problem, in their words from discovery.
2. Objectives: what success looks like.
3. Measures: how you'll both know — numbers.
4. Value: what achieving it is worth to them (they said it on the call).
5. Approach and options: three ways to work together.
6. What you need from them: access, a sponsor, budget for tools or ads.
7. Timing and terms: start date, payment, notice.

Keep it short: two or three pages. Long proposals are read as padding.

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
            QA("Your draft proposal opens with your bio and a services list. The CEO forwards it to the CFO. What should the CFO read first?", "Their situation and objectives in their words, how success will be measured, and the value — then the options, what you need from them, and timing and terms. Your bio isn't needed; the call did that."),
            QA("Why offer three options instead of one price?", "They anchor the middle, catch price-sensitive buyers, and turn 'whether' into 'which'."),
            QA("You emailed the proposal a week after the call. What should you have done?", "Sent it within 48 hours and walked through it live on a call."),
        ),
        example = """
Situation (Maya's words): "Growth has been flat for three quarters, sales says half the leads are clinics too small to afford us, and the board wants answers in seven weeks."
Objective: marketing-sourced pipeline that fits the ICP.
Measures: qualified demos per month from 12 to 30; pipeline from marketing ≥ 50% by Q3.
Value (her words): "If that half went to real prospects, we'd hit plan."
Options (each starts with the three-week diagnostic, $6k, half credited if they continue within 30 days; each is built to reach the objective): Advisory — the plan plus a monthly strategy session and your marketer's coaching, $5k/mo · Growth Lead — you run the plan, the team and the weekly meeting, $9k/mo · Growth Lead + sales alignment — adds the sales process, SLA and forecast, $13k/mo.

Elsewhere — a proposal to a PE-backed CEO and operating partner: the Value section was in dollars of EBITDA and enterprise value, not pipeline. Options: 100-Day Commercial Plan $28k · Plan + 6-month Value Creation Lead at $18k/month · Plan + Lead + pricing workstream with finance at $24k/month. The middle option was chosen.
""".trim(),
        exercise = Exercise(
            "Write a proposal outline for a prospect in your niche: situation (their words), objective, two measures, value, three options with prices, and what you need from them.",
            listOf("Uses the client's language", "Measurable objectives", "Three well-designed options", "Inputs from client stated"),
        ),
        template = "proposal",
        sources = listOf("Alan Weiss — Million Dollar Consulting Proposals", "Blair Enns — Pricing Creativity"),
        withAi = """
An agent can turn call notes into a draft proposal in minutes; speed is no longer the differentiator. Check the draft against the call — agents add generic objectives and lose the client's own words. Buyers may also have an assistant compare proposals, so make objectives, measures and value explicit enough to survive a summary.
""".trim(),
        deeper = """
Writing a proposal that closes.

Agree the content on the call: before you write, confirm the situation, objectives and measures out loud ('So success in six months looks like…'). The proposal then reflects what they already agreed to.

The sections (Weiss):
- Situation: their words, briefly.
- Objectives: three to five outcomes.
- Measures: how you'll both know it worked.
- Value: what achieving the objectives is worth (in revenue, time, risk reduced).
- Options: three, each with scope, timeline and price.
- What you need from them: access, people, decisions.
- Timing and terms: start date, payment terms, notice.
Two or three pages. No bio, no case studies unless asked — the call already did that work.

Designing three options: the first meets the core objective with a narrower scope; the second (the one you expect them to choose) fully meets the objectives; the third adds more value (a broader scope, faster timeline, extra work streams). Each should be a real choice.

Walking through it live: share your screen; go section by section; pause after objectives and value to confirm; present options and ask which fits best; handle questions; agree the next step on the call.

After the walkthrough: send the final version with any changes and the agreement for signature the same day. If they need to share it internally, offer a short summary or a call with the other decision-makers.

Common mistakes: sending proposals without a call; long documents with boilerplate; options that differ only by price; and no clear next step or deadline.

Terms to put in every proposal so you're protected: your planned time off and how it's covered; travel and reasonable daily expenses paid by the client when they ask you to travel; paid tools, software and media budgets billed to the client, not included in your fee; your working hours and communication boundaries (and what counts as an emergency); how extra work beyond scope is priced; and payment monthly in advance. If the client ends the engagement, the notice period applies and fees already due aren't refunded; if you end it without cause, refund the unworked part of the month pro rata. Clarity here prevents the slow resentment that ends good engagements.
""".trim(),
        breaks = """
Three options can confuse a buyer who has already decided what they want. If they've clearly asked for one specific scope, present that with one alternative, not a menu.

In enterprise and public procurement, proposals must follow strict formats and may be scored by people who weren't on the calls. Weiss's structure still helps, but compliance with the format comes first.

And 'walk through it live' isn't always possible across time zones or with busy committees. Record a short video walkthrough as the fallback.
""".trim(),
    ),

    Lesson("clo9", "The price conversation", 7, """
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
            QA("'That's more than we expected.' What do you say first, and why?", "'Expected compared to what?' It tells you the anchor in their head — an agency fee, a freelancer, a salary — so you can reframe against the right comparison instead of defending the number."),
            QA("Budget is \$6k, your price \$9k for the scope discussed. What do you offer?", "A smaller scope at \$6k — one day a week, strategy and leading their marketer, no agency management — or the full scope at \$9k. Never the same scope for less."),
        ),
        example = """
Karim: "Nine thousand is a lot."
You: "It's a real number. Compared to what you were expecting?"
Karim: "We were thinking more like a freelancer."
You: "That makes sense — a freelancer would execute campaigns. What you described is deciding which channel the next million comes from and making your new hire effective. If that's not what you need, a freelancer is the right call and I'll happily recommend one."

Elsewhere — Northline's COO said, "That's more than the agency." The answer: "Compared with the agency, yes. The agency runs ads; I'm deciding whether doubling spend makes you money. On your numbers, paid social that reaches existing customers is costing about $400k a year of a $1.8M budget. Is that the problem you want solved?"
""".trim(),
        exercise = Exercise(
            "Write how you'd say your retainer price to a founder (with value and alternative anchored first), and your answer to \"that's more than we expected\".",
            listOf("Value and alternative anchored first", "Price said plainly", "Calm, curious handling of the reaction", "No discounting"),
        ),
        sources = listOf("Blair Enns — Pricing Creativity", "Jonathan Stark — Hourly Billing Is Nuts"),
        withAi = """
Buyers can ask an assistant for 'typical fractional CMO rates' in seconds, and the answer will be a broad market range. Don't argue with it: anchor on the value of their problem and the cost of their real alternative, which no general range includes.
""".trim(),
        deeper = """
Handling price conversations with confidence.

Before the conversation: know your price for each option, your walk-away point, the trades you're willing to make, and the value case in their numbers.

Saying the price: state it plainly and stop. 'The retainer is nine thousand a month, with a three-month minimum.' Then wait. Silence is their time to think, not a signal to discount.

Responding to reactions:
- 'More than we expected.' → 'Expected compared to what?' Then reframe the comparison (a full-time CMO's total cost, an agency that executes but doesn't own the outcome, the cost of the problem).
- 'We don't have that budget.' → 'What budget were you thinking?' Then offer a smaller scope that fits, explaining what it does and doesn't include.
- 'Can you do better on price?' → 'I can't do the same work for less, but we could adjust the scope or the terms — would a longer commitment or prepayment help?'

Anchoring early: mention the value of the problem and the cost of alternatives during discovery and in the proposal, before price appears. Price then lands against a bigger number.

Knowing when to walk away: if the budget is far below what the work requires and scope can't shrink enough to still deliver results, say so honestly and offer an alternative (advisory, a referral, a later start). Taking underpriced work hurts your results and your future pricing.

Common mistakes: apologising for the price; offering discounts before being asked; explaining your costs; and agreeing to the same scope for less.
""".trim(),
        breaks = """
In some cultures, silence after a price is uncomfortable or seen as aggressive; a brief, calm explanation can be more natural. Adapt the style, keep the substance (anchor value, state price, don't discount reflexively).

Scope reduction isn't always possible — sometimes the work genuinely needs the full scope. Then the honest answer is that a smaller budget can't buy the outcome, and walking away is better than under-delivering.

And anchoring on the cost of the problem works only when the buyer agrees on that cost. If they don't believe the number, go back to discovery rather than pushing the price.
""".trim(),
    ),

    Lesson("clo3", "Objections are questions", 8, """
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
            QA("'We need to think about the timing.' What do you say next?", "Treat it as a risk question: 'Of course — what would need to be true for the timing to be right?' Then tie back to their own deadline (the board meeting, the season) and offer a smaller first step if the risk is the size of the commitment."),
            QA("You suspect the CEO thinks fractionals are part-time and distracted. What's Voss's move?", "An accusation audit: name it first — 'You're probably thinking a part-timer can't be close enough to the business…'"),
            QA("'Why not just hire an agency?' The founder is serious. How do you answer?", "Agencies execute; you decide what's worth executing, lead the agency against a brief, and own the number. Many clients need both — the question is who decides what the agency does."),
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
        withAi = """
Expect a new objection: 'Why can't we do this with AI and our team?' Answer with the difference between tools and outcomes: accountability, judgment, leading people and agents, and the results you've delivered elsewhere.
""".trim(),
        deeper = """
An objection playbook for fractionals.

The general method: (1) pause; (2) acknowledge ('That's a fair concern'); (3) ask what's behind it ('Can you tell me more about what worries you?'); (4) answer the real concern with evidence; (5) check ('Does that address it?').

Common objections and strong answers:
- 'Why not hire full-time?' → Compare honestly: time to hire, cost, risk, and what stage they're at. Offer to help hire the full-time leader when the time is right.
- 'Why not an agency?' → Agencies execute; you decide what's worth executing and hold them accountable. Many clients need both.
- 'You're only here two days a week.' → Explain the operating system (weekly meeting, owners, dashboard) that keeps work moving, and share examples.
- 'We tried a consultant; it didn't work.' → Ask what went wrong; explain how your approach is different (ownership of a number, execution through the team).
- 'Now isn't the right time.' → Ask what would make it the right time; quantify the cost of waiting.
- 'We'll think about it.' → 'What would you need to see to feel confident either way?'

Accusation audits: name the likely concern before they raise it, especially for known sensitivities ('You might be wondering whether someone part-time can really understand the business…').

Preventing objections: most objections are better handled earlier — in discovery, in the reframe, in the proposal — than at the end. If the same objection keeps appearing, change your process to address it upfront.

Common mistakes: arguing; answering the surface objection without finding the real concern; giving long defensive explanations; and treating every objection as a no.
""".trim(),
        breaks = """
Not every objection is a hidden question. Sometimes 'too expensive' really means no budget, and 'bad timing' really means a frozen hiring plan. Accept real constraints gracefully and stay in touch.

Accusation audits can feel manipulative if overdone or insincere. Use one, honestly, when a concern is obvious — not as a script on every call.

And pushing for a decision too early can kill a good deal in a complex organisation. If the buyer genuinely needs internal steps, help them map those steps (a mutual action plan) rather than forcing a yes.
""".trim(),
    ),

    Lesson("clo10", "Negotiate by trading", 7, """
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
            QA("The founder needs your fee 25% lower. What do you put on the table instead of a discount?", "A narrower scope, a longer commitment, prepayment, a case study and referrals, or a performance component — each one worth something to you in exchange."),
            QA("The founder insists on a price you can't accept and says 'take it or leave it'. How do you push back without saying no?", "A calibrated question: 'How am I supposed to deliver the pipeline target on that budget?' — it makes them solve your constraint, and often surfaces a scope change or another budget line."),
            QA("A founder offers \$5k against your \$10k and says it's the final budget. What's your first move?", "A calibrated question: 'How did you land on five?' — find the real constraint, then trade scope, term or structure. Never the same scope for half the price."),
        ),
        example = """
Karim: "Could you do four thousand?"
You: "How did you land on four?"
Karim: "That's what we budgeted, honestly. Maybe seven at a stretch."
You: "Seven I can work with if we narrow it: one day a week, I own strategy and lead your new hire, and you prepay the quarter. Or nine with the full scope we discussed. Which fits better?"

Elsewhere — advising ShiftWell's enterprise group deal (see the Spar procurement role-play), the same rule applied to a client's negotiation. Procurement asked for 30% off. Gave: 6% off, a three-year price lock, a phased rollout over two quarters. Got: a three-year term instead of one, and net-60 payment instead of the net-120 they asked for. Total contract value rose; annual price barely moved.
""".trim(),
        exercise = Exercise(
            "A founder offers half your retainer price. Write your response: a calibrated question, then two trade options with clear scope changes.",
            listOf("Doesn't cave", "Finds the real constraint", "Trades are coherent", "Relationship stays warm"),
        ),
        sources = listOf("Chris Voss — Never Split the Difference", "Blair Enns — Pricing Creativity"),
        withAi = """
Negotiation with a founder is a human exchange, and it should stay one. Where AI helps is preparation: have an agent list your tradeable items, model what each option is worth to you, and role-play the founder's likely counters before the call.
""".trim(),
        deeper = """
Negotiating like a professional.

Prepare: know your ideal outcome, your acceptable range, your walk-away point, and your list of tradeable items (scope, term, payment terms, start date, case study rights, referrals, performance components). Estimate what the other side values most.

During the negotiation:
- Your proposal is the anchor — the first credible number shapes the range. Let them react to it, and ask what drives their counter; that reveals what matters to them.
- Know your BATNA — your best alternative if this deal fails (another prospect close to signing, a stronger month without this client). It sets your walk-away point and keeps you calm.
- With several parties (a CEO, a CFO and an operating partner), find out who decides what before you negotiate: price with the CFO, scope with the CEO, the deal with whoever holds the budget. Never negotiate against yourself between them.
- At renewal, raise rates with 60 days' notice, tied to the results: 'Over the year we've moved pipeline from X to Y. From April my fee for this scope is Z; if you'd like to keep the current fee, here's the narrower scope it buys.'
- Ask calibrated questions: 'How did you arrive at that number?' 'What would need to be true for this to work?'
- Trade, never give: every concession gets something in return ('If we move to a six-month commitment paid quarterly, I can reduce the monthly fee').
- Keep the package in view: negotiate the whole deal, not one item at a time.
- Use silence and patience; don't fill gaps with concessions.

Saying no well: 'How am I supposed to do that?' or 'I can't do that at this scope, but here's what I can do…' Then offer an alternative.

Performance components: if used, define them precisely (metric, baseline, measurement, cap, timing) and keep a base fee that covers your cost (Scaling track).

Knowing when to stop: if the deal only works by undermining the results you'd deliver, walk away politely. Clients respect professionals who hold their value; they often return later.

After agreement: confirm everything in writing the same day.

Common mistakes: splitting the difference by reflex; negotiating against yourself; agreeing to vague performance terms; and making concessions to relieve tension.
""".trim(),
        breaks = """
Performance components look like trades but can create disputes when attribution is unclear or the client controls key levers (pricing, sales). Use them only with clean data and precise terms (Scaling track).

Sometimes walking away is the right negotiation outcome, but early in your practice the opportunity cost of an empty month is real. Know your walk-away point and your cash position honestly before the call.

And negotiation styles vary across cultures: some expect several rounds and would find an immediate firm answer rude. Build room for the process without giving up the principle of trading.
""".trim(),
    ),

    Lesson("clo11", "Stalled deals", 7, """
Most lost fractional deals aren't lost to a competitor. They're lost to no decision — and no decision has two different causes.

Matthew Dixon and Ted McKenna's analysis of millions of sales calls (The JOLT Effect) found that 40–60% of qualified deals end in no decision. In a minority, the buyer prefers the status quo: they aren't convinced change is worth it. In most, the buyer has agreed they should change but can't choose, out of fear of making a mistake. The two need opposite treatment. Status-quo preference needs a stronger case for change. Indecision gets worse when you push urgency or the cost of waiting, because it raises the fear. First diagnose which you face (your own pre-step: questions about outcomes and fit point to value; requests for more references, options and time point to fear). Then, for indecision, JOLT:
- Judge the indecision: gauge how indecisive this buyer is and why — too many options, not enough information, or worry about the outcome.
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
            QA("A deal stalls after a great call, no competitor involved. The founder asks for 'a few more references'. What's likely going on?", "Indecision — they want to change but fear choosing wrong. More references feed the doubt. Give a clear recommendation, narrow the choice, and take risk off the table with a smaller first step."),
            QA("The buyer agrees the problem is costly but keeps asking for more case studies, more options and more time. Which approach — and what would make it worse?", "JOLT: gauge how stuck they are, recommend one option, stop sending more material, and offer a smaller first step or guarantee. Pushing urgency or the cost of waiting makes a fearful buyer more stuck."),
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
        withAi = """
Stalled buyers often keep researching with AI, which can widen their options and deepen indecision. Limit exploration with a clear recommendation and a small, safe first step.
""".trim(),
        deeper = """
Reviving stalled deals, step by step.

1. Diagnose: is it a value problem (they're not convinced) or a fear problem (they're convinced but afraid to choose)? Signs of value problems: questions about outcomes, fit and alternatives. Signs of fear: asking for more references, more options, more time, or worrying about what happens if it fails.
2. For value problems: go back to discovery — what's changed, what concerns remain, what would make the case compelling. Sometimes the honest answer is that it's not a fit.
3. For fear problems (JOLT):
- Judge the indecision: gauge how stuck they are, and which of the three causes (options, information, outcome) is driving it.
- Offer a recommendation: 'In your situation, I'd start with the diagnostic and decide on the retainer afterwards.'
- Limit exploration: don't send more options or information; narrow the choice.
- Take risk off the table: smaller first step, guarantees, clear exit points, references from similar clients.
4. Re-engage with a no-oriented question: 'Have you decided to put this on hold?' People respond to protect their position.
5. If there's still no movement, close gracefully: 'I'll assume this isn't a priority right now and close the file — let me know if that changes.'

Preventing stalls: confirm decision process and timeline early; use mutual action plans for larger deals; keep a clear next step on the calendar after every interaction; and make your recommendation explicit.

Common mistakes: sending 'just checking in' messages; adding more options; discounting to force a decision; and never closing the file, which keeps false hope in your pipeline.
""".trim(),
        breaks = """
Graceful-close messages ('should I close the file?') work once. Used repeatedly or too early, they feel manipulative. Keep them for genuine stalls.

Some stalls are real external events: budget freezes, reorganisations, a key person leaving. No technique fixes those; stay useful and patient.

And JOLT's advice to 'limit exploration' assumes the buyer has enough information. If they're stuck because they genuinely lack a fact they need, give it — and only it.
""".trim(),
    ),

    Lesson("clo12", "From yes to kickoff", 6, """
A yes isn't a client until it's signed, paid and started. The gap between them is where deals die and first impressions are made.

Within 24 hours of the yes, send: the agreement (scope, price, term, notice, confidentiality), the first invoice, and a kickoff plan with dates.

Keep the contract simple but complete:
- Scope and responsibilities; fees and payment terms (monthly in advance is standard for retainers); term and notice period (often 30 days after an initial period); what happens at the end.
- Confidentiality and IP: the client owns their data and the work made for them; you keep your methods, templates and know-how.
- Protection for you: a cap on your liability (commonly the fees paid in the previous few months), professional indemnity insurance, and — if they give you an officer-style title such as "CMO" — written limits on your authority to spend or sign, and confirmation you're covered by their directors' and officers' insurance or are not acting as an officer.
- Status: independent contractor, with the facts to match (your own tools, schedule and other clients) — the UK's IR35 rules and US classification tests look at the reality, not the label.
- Data: a data processing agreement where you'll handle personal data in their CRM or ad accounts, and a clause on which AI tools may process their data, with their written consent.
- Non-solicitation of each other's staff, if you want it — kept reasonable.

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
            QA("A client wants to pay at the end of each month, with no notice period. What do you agree to?", "Monthly in advance with a notice period (often 30 days after an initial term) — it's standard for retainers, protects your capacity planning, and filters out clients who want to stop on a whim."),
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
        withAi = """
Agents can fill your lawyer-approved contract template, draft the kickoff plan and chase access requests in minutes. Two limits: never send AI-drafted contract terms that a lawyer hasn't approved, and get the client's written consent before any of their data goes into an AI tool — put the approved tools in the agreement. Use the time saved to make the first week's human contact excellent.
""".trim(),
        deeper = """
Starting an engagement well.

Within 24 hours of yes: send the agreement (scope, fee, term, payment, notice, confidentiality, IP, liability), the first invoice (in advance), and a kickoff plan with dates: access requests, interviews, first meeting, first deliverable.

The kickoff checklist:
- Access: CRM, analytics, ad accounts, marketing automation, finance data (spend, revenue, churn), shared drives, communication channels.
- People: introductions to the team, sales, product, success and agencies; recurring meetings booked.
- Baseline: record the ten numbers on day one.
- Communication: how and when you'll report; how to reach you; the internal sponsor who unblocks access.
- Expectations: 30/60/90-day goals agreed in writing.

Week one wins: a clear read of the situation shared with the CEO; a quick fix that saves money or time; the first weekly meeting held with a simple dashboard. Early momentum builds confidence for harder decisions later.

The kickoff meeting with the team: introduce yourself and how you'll work, explain the first 30 days, ask each person what they think is working and broken, and set the first weekly meeting.

Administrative hygiene: invoice on schedule; track time spent informally to watch for scope creep; keep notes and decisions in a shared place the client owns.

Common mistakes: starting work before the agreement is signed; delayed access eating the first weeks; no baseline; and too much listening without any early visible action.
""".trim(),
        breaks = """
Some clients take weeks to sign, then expect you to start immediately. Agree a start date that allows access to be ready; starting without access wastes your first month.

Contracts vary by country and company; a large company's paper may override your simple terms. Read their terms carefully (liability, IP, payment) — and get legal review for anything unusual.

And week-one wins must be real, not theatre. A 'quick win' that later turns out wrong costs more trust than it gained.
""".trim(),
    ),
))
