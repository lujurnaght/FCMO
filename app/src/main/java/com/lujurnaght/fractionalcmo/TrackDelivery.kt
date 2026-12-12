package com.lujurnaght.fractionalcmo

/** Track: Delivery & retention. Keeping clients, proving it, growing them. */
val DELIVERY = Track("delivery", "Delivery & retention", "The CEO, the team, proof, reporting, bad news, renewal and exit.", listOf(

    Lesson("del1", "Managing the CEO", 7, """
Your real client is usually the CEO. The relationship decides renewals more than results do.

Rules that work:
- A weekly one-to-one with a short written agenda: progress, decisions needed, risks.
- No surprises, ever. Bad news travels early and comes with a plan.
- Disagree in private, commit in public. Never undermine the CEO in front of the team.
- Bring options with a recommendation, not problems.
- Speak revenue: "this adds about $80k of pipeline a month at this cost", not "this boosts awareness".

Understand their style. Some CEOs want detail, some want a one-line answer. Some decide fast, some need to think. Adapt the format; keep the substance.

Founders are often attached to past marketing decisions they made themselves. Change them with evidence and respect: "That worked brilliantly to get you here; the next stage needs something different."

A CEO who trusts your judgment renews and refers. One who has to check your work replaces you.
""".trim(),
        listOf(
            "Weekly CEO one-to-one with a written agenda.",
            "Deliver bad news early, with a plan.",
            "Bring options with a recommendation.",
        ),
        listOf(
            QA("Your CEO learns about a bad pipeline week from the dashboard before hearing it from you. Which rules broke, and what do you do now?", "No surprises, and the weekly one-to-one that should have carried it. Now: tell them yourself today — what happened, why, what you're doing — and agree that bad news reaches them from you before any dashboard."),
            QA("The founder built the business on trade shows; the data says cut three of five. How do you bring it to them?", "Respect why it worked before, show what changed with evidence (cost per opportunity by show), keep the two that still produce, and propose a test for the rest. Attacking a founder's past success makes them defend it."),
            QA("The CEO publicly overrules your recommendation in front of the team. What do you do?", "Commit in public, disagree in private: support the decision in the room, then raise your concerns one-to-one with evidence and a checkpoint to revisit."),
            QA("Your new CEO is a former CFO who skims your narrative updates. What do you change?", "Lead with the numbers — cost per opportunity, payback, variance to plan — and cut the narrative. Match reporting to the CEO's background, and ask what they want to see."),
        ),
        example = """
Weekly 1:1 agenda (sent the day before): (1) Pipeline vs plan: +9%. (2) Decision needed: partner revenue share 15% or 20%? I recommend 20% — reasons attached. (3) Risk: homepage launch slips a week (designer ill); no effect on Q3 target.

Elsewhere — managing up in a PE-backed company means two principals: the CEO and the operating partner. Rule that kept trust: never tell the operating partner anything the CEO hasn't heard first, and never let the CEO be surprised by what the fund asks you.
""".trim(),
        exercise = Exercise(
            "Write next week's one-to-one agenda for a CEO client in your niche, including one decision with your recommendation and one risk.",
            listOf("Concise and prioritised", "Clear recommendation", "Risk with mitigation", "Revenue language"),
        ),
        template = "renewal",
        sources = listOf("Michael Watkins — The First 90 Days (managing up)"),
        withAi = """
CEOs increasingly get AI-generated advice on marketing — sometimes contradicting yours. Don't compete with it; use it. Invite the CEO to share what the AI said, and show where it's right, where it's generic, and why your recommendation fits their company.
""".trim(),
        deeper = """
Building the CEO relationship over the engagement.

The weekly one-to-one (30 minutes): the numbers against target (two minutes), progress on bets, the one or two decisions you need from them, risks you see, and anything they want to raise. Send a short written agenda the day before. Keep it about decisions, not activity.

No surprises: bad news reaches the CEO from you, early, with your analysis and plan. Good news too — CEOs like hearing wins before the board does.

Disagreeing well: in private, with evidence, framed as a recommendation with trade-offs ('I'd keep the trade show budget in search for two more months because…'). If the CEO decides otherwise, commit publicly and track the result honestly. Revisit with data later if needed.

Options with a recommendation: for every decision you bring, present two or three options with consequences, and say which you recommend and why. It respects the CEO's role while showing you own the thinking.

Revenue language: frame everything in pipeline, revenue, margin, cash and risk. Translate marketing metrics before they reach the CEO.

Adapting to the CEO's style: some want data first, others the story; some want written updates, others conversations; some want to be involved in details, others only in decisions. Ask early how they like to work, and watch how they react.

When the relationship strains: name it directly in a one-to-one ('I sense you're not confident in the direction — what's driving that?'), listen, and agree what would rebuild confidence. Avoiding the conversation is how engagements end quietly.

Common mistakes: status updates instead of decisions; surprising the CEO in meetings; agreeing to everything; and becoming the CEO's marketing assistant instead of their peer.

Read the CEO's background before you design your reporting. A CEO who came up through finance or accounting usually wants precise numbers — cost per opportunity, payback, variance to plan — and little narrative; activity reports will irritate them. A CEO who came up through sales usually wants momentum and visible action; a month of analysis before anything ships will make them anxious, even if the analysis is right. A founder-engineer may want the system and the logic. Match the format and emphasis to the person — and confirm by simply asking what they want to see each week.
""".trim(),
        breaks = """
Some CEOs don't want a weekly one-to-one; they want a two-line message and a monthly review. Adapt the format to their style; keep the substance (no surprises, recommendations, revenue language).

'Disagree in private, commit in public' has limits. If a decision is unethical, illegal, or will clearly harm customers, committing publicly isn't loyalty — escalate or step away.

And a CEO who checks all your work may be signalling a trust gap — or just their personality. Ask directly what would make them comfortable delegating more.
""".trim(),
    ),

    Lesson("del4", "Leading a team that isn't yours", 7, """
You'll lead people who don't report to you full time, who were there before you, and who may feel threatened. Influence comes from clarity, respect and making their work matter.

In the first weeks: meet everyone one-to-one, ask what's working, what's frustrating, and what they'd change. Take their answers seriously — they know things you don't.

Give clear ownership: each person owns a bet or a channel, with a target they helped set. People commit to goals they shaped.

Make them look good. Credit them publicly for wins, especially in front of the CEO. Take responsibility for misses yourself.

Remove obstacles: approvals, tools, unclear priorities. Often the fastest performance gain is unblocking.

Develop people: give feedback that's specific and timely, share how you think, and teach the frameworks you use. The team you leave behind is part of your legacy — and of your references.

Handle resistance directly and kindly: ask what's behind it. Usually it's fear of losing status or a disagreement worth hearing.
""".trim(),
        listOf(
            "Meet every team member one-to-one in week one.",
            "Let people help set the targets they own.",
            "Credit the team publicly; own misses yourself.",
        ),
        listOf(
            QA("You inherit a demotivated team of three who've had four marketing leaders in two years. What's your first week?", "One-to-ones with each: what's working, what's frustrating, what they'd change. Then fix one thing they raised quickly. Trust comes from being heard and seeing action, not from a new plan."),
            QA("You set ambitious quarterly targets alone; the team quietly ignores them. What do you change next quarter?", "Set them together: share the business goal and the constraints, let the team propose how to get there and what it needs. People commit to goals they helped shape."),
            QA("The team is slow to ship. Before pushing harder, what do you look for?", "Obstacles you can remove: slow approvals, missing access, unclear priorities, too many projects at once. Removing one blocker often does more than any amount of pressure."),
            QA("A team member quietly ignores the plan and runs their own projects. First move?", "A direct, private conversation: ask what's behind it (disagreement, fear, overload), listen, then agree ownership and a target they help set."),
        ),
        example = """
Sara, the marketer, is guarded — she'd hoped to become Head of Marketing.
You: "My job is partly to make the case for exactly that. Let's make the demand-gen bet yours, with a target you set with me, and you present the results to the CEO each month." Three months later she's presenting to the board.

Elsewhere — leading an agency-heavy team at Northline: no direct reports, just a retention marketer and three agencies. Influence came from clear briefs, a single weekly review, and crediting the agencies' work in front of the COO — the paid social studio's best creative lead asked to stay on the account when the studio rotated staff.
""".trim(),
        exercise = Exercise(
            "A client's marketer resents your arrival. Write what you'd say in your first one-to-one and how you'd structure their ownership.",
            listOf("Empathetic and direct", "Clear ownership offered", "Builds their visibility", "Professional boundaries"),
        ),
        sources = listOf("Kim Scott — Radical Candor", "Andy Grove — High Output Management"),
        withAi = """
Many teams now fear AI will replace them. Name it in your first one-to-ones: which tasks agents will take, which skills will matter more (briefing, reviewing, owning outcomes), and how each person's role could grow. People who learn to direct agents become more valuable; people left guessing resist.
""".trim(),
        deeper = """
Leading a team you didn't hire.

The first two weeks: one-to-ones with everyone (what's working, what's frustrating, what they'd change, what they want for their career). Look at their work and results. Avoid big judgments until you have evidence.

Setting direction: share the diagnosis and strategy with the team early, explain why, and invite challenge. Give each person clear ownership of a number or a bet that fits their strengths. Let them help set targets.

Removing obstacles: ask every week what's blocking them — approvals, tools, data, unclear priorities, other teams. Fixing these is often the fastest performance gain.

Coaching as a part-time leader: regular one-to-ones (fortnightly is often enough), feedback on real work (specific and timely), and teaching your thinking ('here's how I'd decide this') so they can make decisions without you.

Handling performance problems: be clear about expectations, give specific feedback with examples, agree a plan with support and a timeline, and document it. If it doesn't improve, discuss with the CEO and act fairly. Avoiding the issue hurts the person and the team.

Developing the next leader: identify who could lead marketing after you; give them stretch responsibilities, visibility with the CEO, and coaching. Making yourself unnecessary is part of the job.

Common mistakes: changing everything in the first month; managing through the CEO instead of directly; giving vague feedback; taking credit for the team's work; and leaving the team dependent on you.
""".trim(),
        breaks = """
Making people look good doesn't mean hiding poor performance. If someone isn't capable of the role after clear goals and support, tell the CEO honestly — protecting a weak performer hurts the team and your credibility.

In PE-backed companies, team changes may be part of the plan from day one. Be honest with people where you can, and don't promise roles you don't control.

And as a fractional, you may not have formal authority over anyone. If influence isn't working on something critical, ask the CEO to make ownership explicit.
""".trim(),
    ),

    Lesson("del2", "Proof and case studies", 7, """
Proof is the currency of your practice. Without it, every sale starts from zero.

Record the baseline on day one: the key numbers before you started. Without a baseline, you can't prove anything later.

At milestones, write the case study:
- Situation: the company (anonymised if needed) and the problem, in numbers.
- What you did: the diagnosis and the few key decisions — not a list of activities.
- Results: before and after, with time frame.
- Quote: the CEO in their words.

Ask for permission early: put a case-study clause in your contract (anonymised by default, named with approval).

Ask for testimonials and referrals at the moment of a win — a record month, a great board meeting — when gratitude is highest. Make it easy: offer to draft the quote for their approval.

Turn each case into several assets: a one-page PDF, a LinkedIn post, a talk section, a slide in your proposals.
""".trim(),
        listOf(
            "Baseline on day one.",
            "Put a case-study clause in every contract.",
            "Ask for the testimonial at the win, and offer to draft it.",
        ),
        listOf(
            QA("Your case study lists 14 activities over six months. A prospect skims it in 20 seconds. What should they read?", "Situation, the two or three key decisions, results with numbers and a time frame, and the client's quote — under 200 words."),
            QA("The client just told you pipeline hit a record. When do you ask for a testimonial, and how?", "Now, at the moment of the win — offer to draft a short quote in their words for their approval, and ask if they'd be a reference for one similar company."),
            QA("The client agreed to a testimonial six weeks ago and hasn't written it. What do you do?", "Draft it for them from their own words on calls, keep it to two sentences with one number, and ask for a yes or an edit. Most people want to help; they don't want to write."),
            QA("Your best result has no baseline recorded. Can you still use it as a case study?", "Only carefully — reconstruct the baseline from data the client can verify, or describe it qualitatively. Then record baselines on day one for every future client."),
        ),
        example = """
"B2B SaaS for clinics, $3.2M ARR, flat for three quarters. Diagnosis: half of demand came from clinics too small to buy. Decisions: narrowed ICP, rebuilt message around double bookings, launched a partner channel. In 90 days: qualified demos 120 → 165 a month, win rate 14% → 22%, CAC payback 15 → 12 months. 'For the first time, I'm not the only person bringing in deals.' — Maya O., CEO."

Elsewhere — a PE case study, anonymised: "Field-service software, newly PE-acquired, $22M revenue. Decisions: cut three trade shows, installed-base upsell programme, discount governance. Year one: EBITDA +$1.8M from marketing-led lines; price realisation 70% → 82% of list. 'The first commercial plan our board could check line by line.' — Operating partner."
""".trim(),
        exercise = Exercise(
            "Write a case study (real or realistic) for your niche in under 200 words: situation, key decisions, results, quote.",
            listOf("Numbers before/after", "Decisions, not activities", "Credible quote", "Concise"),
        ),
        template = "case",
        sources = listOf("Alan Weiss — Million Dollar Consulting"),
        withAi = """
AI can draft case studies from call transcripts and CRM data. The value is still in the client's real numbers and words — get permission, verify every figure, and keep the quote genuine.
""".trim(),
        deeper = """
Turning results into case studies, step by step.

1. Record the baseline at kickoff — the starting numbers you'll compare against.
2. Track decisions and results during the engagement in your notes: what you decided, why, and what happened.
3. At a milestone or the end, draft the case study: situation (company type, stage, problem in a sentence or two), key decisions (three, with your reasoning), results (numbers with time frame), and a quote.
4. Ask for permission: named or anonymised, which numbers can be shared. Make it easy by sending the draft.
5. Draft the client's quote for them to edit: specific to the change they saw, in their voice.
6. Use it everywhere: proposals, your site, content, outreach, referral blurbs.

Writing case studies that persuade: lead with the problem buyers recognise; show decisions, not just activities (buyers want to see your judgment); give results with context (from what to what, over how long); credit the team; keep it to one page.

Testimonials: ask at moments of success, offer a draft, and ask for specifics ('What changed for you?'). LinkedIn recommendations, video clips and references by phone all help.

When clients can't share: anonymise by industry and size, use ranges, or offer references by phone. Even an anonymised story with real numbers beats generic claims.

Common mistakes: no baseline; waiting until the end and losing details; vague results; claiming all the credit; and case studies about activities rather than outcomes.
""".trim(),
        breaks = """
Clients in competitive or regulated industries often won't allow named case studies, and some won't allow numbers at all. Anonymised stories with ranges still persuade; so do references by phone.

Attributing a result fully to yourself is tempting and usually wrong — the team, the product and the market contributed. Buyers trust case studies that credit others and explain your specific decisions.

And results can reverse after you leave. Date your case studies and don't overstate durability.
""".trim(),
    ),

    Lesson("del5", "When things go wrong", 7, """
Every engagement hits a bad month: a missed target, a failed launch, a channel collapsing, a key person leaving. How you handle it decides whether you're renewed.

Tell first. The CEO should hear bad news from you, early, before they see it in a dashboard or hear it from sales.

Use a simple structure: what happened (facts, numbers), why (your honest diagnosis — including your own part), what you're doing about it (the plan, with dates), and what you need from them.

Own your part without self-flagellation. "I underestimated how long partner onboarding takes" is credible. Blaming the team, the market or the agency isn't — even when they contributed.

Separate noise from trend. One bad month may be variance; three is a pattern. Show which it is with data.

Reset expectations if the plan was wrong. It's better to revise a target with a clear reason than to miss it silently every month.

Handled well, a crisis builds more trust than a smooth quarter.
""".trim(),
        listOf(
            "Bring bad news first, early, with a plan.",
            "Use facts → why → plan → what you need.",
            "Own your part; never blame the team in public.",
        ),
        listOf(
            QA("Pipeline missed by 25% and the CEO asks 'what happened?'. Structure your answer.", "What happened (the facts), why (including your part), the plan to recover with dates, and what you need from them. In that order, without defending first."),
            QA("Pipeline is down 20% this month after a strong quarter. The CEO wants to change channels. What do you say?", "One month can be variance; three is a pattern. Check whether the drop is in one source or segment, explain what you're watching, and set a date to decide — don't overreact to one data point."),
            QA("You realise mid-month you'll miss the quarter's pipeline target by 25%. When do you tell the CEO?", "Now — before the dashboard or sales tells them — with facts, your honest diagnosis including your part, the recovery plan with dates, and what you need from them."),
        ),
        example = """
"Maya — before you see the dashboard: pipeline was $210k below plan in October. Why: the partner launch slipped three weeks, and I didn't build that risk into the forecast — my miss. Plan: two co-webinars with the partner in November, plus $8k moved from brand to high-intent search for six weeks. I expect to recover about two-thirds of the gap by mid-December. I need you to call their CEO this week to lock the webinar dates."

Elsewhere — the PE version (see the Spar 'monthly review you missed' role-play): the upsell line was 35% behind. The message to the operating partner separated causes (CS talk track late — my miss; engineering freeze — outside my control), showed early accounts converting above plan, and revised the forecast with dates, rather than defending the original number.
""".trim(),
        exercise = Exercise(
            "You missed the quarterly pipeline target by 25% for a client in your niche. Write the message to the CEO using the four-part structure.",
            listOf("Facts first", "Honest ownership", "Credible plan with dates", "Clear ask"),
        ),
        sources = listOf("Kim Scott — Radical Candor"),
        withAi = """
Set up an agent to watch the leading numbers weekly — pipeline created, demo-to-opportunity rate, cost per opportunity — and alert you when any moves more than 15% from plan. You'll see a miss four to six weeks earlier, which is the difference between a recovery plan and an apology.
""".trim(),
        deeper = """
Delivering bad news, step by step.

1. Act early: as soon as you see a target slipping, start preparing. The earlier the warning, the more options remain.
2. Get the facts straight: what happened, the numbers, the trend.
3. Diagnose honestly: why it happened — including your part — separating causes you control from those you don't.
4. Build the plan: what you'll change, by when, what the revised forecast is, and how you'll know it's working.
5. Know what you need: decisions, budget, help from sales or product.
6. Deliver it in person or on a call, not first by email; follow up in writing.

The structure in a few sentences: 'Pipeline is 25% behind target this quarter. The main cause is X; I underestimated Y. Here's what I'm changing and the revised forecast. I need Z from you.'

Variance vs pattern: one bad month may be noise (seasonality, timing of big deals); look at the trend and leading indicators. Three months in a row is a pattern that requires a change of plan.

Revising targets: when the original target was based on wrong assumptions, revise early with clear reasoning. Boards accept revised targets with good reasons; they don't accept silent misses.

After the conversation: report progress against the recovery plan weekly until it's back on track.

Common mistakes: hoping it will fix itself; blaming others; vague plans; burying bad news in long reports; and over-promising a recovery.
""".trim(),
        breaks = """
Owning your part shouldn't become taking the blame for everything. If a miss was caused by decisions outside your control, say so factually, without defensiveness — boards need an accurate diagnosis, not a sacrifice.

Revising targets early is right when the plan was wrong. Revising them every quarter is a pattern that destroys credibility; if forecasts keep missing, fix the forecasting method.

And some crises are bigger than marketing — a product failure, a security breach. Your job then is to support the company's response, not to manage the narrative around marketing's numbers.
""".trim(),
    ),

    Lesson("del3", "Renewal, expansion and a graceful exit", 7, """
Retainers end for three reasons: the goals were reached and nothing new was set, the relationship weakened, or the value stopped being visible. You can prevent all three.

Renew the plan every quarter with fresh goals. A retainer without new goals drifts toward cancellation.

Make value visible: monthly one-page reports against the baseline, and a quarterly review with the CEO.

Expand where you've earned it: more days, sales alignment, pricing work, hiring the team, a new market. Propose expansion at quarterly reviews, tied to the next goal.

Plan the end from the start. The best ending is hiring and onboarding your full-time replacement — the CMO or head of marketing who'll carry the plan forward. It's the most valuable thing you can leave, the referral nobody forgets, and companies (and founders) often hire you again later.

When you leave: a handover document (strategy, decisions, dashboards, access, open risks), a final review against the baseline, and a request for a case study and referrals.
""".trim(),
        listOf(
            "Set new goals every quarter.",
            "Propose expansion at quarterly reviews, tied to a goal.",
            "Leave with a handover, a final review, and referrals.",
        ),
        listOf(
            QA("A client ends a retainer after hitting every goal. Which of the three classic reasons is it, and how could you have prevented it?", "Goals reached with nothing new (others: weakened relationship, invisible value). Agree the next goals before the current ones are met."),
            QA("The CEO asks how you'd ideally end the engagement. What's the best answer, and why say it now?", "By hiring and onboarding my full-time replacement, then stepping down to advisory. Saying it early builds trust — you're there to build their capability, not create dependence."),
            QA("It's your last week with a client. What do you leave behind?", "A handover document (plan, owners, agent workflows, dashboards, decisions log), a final review against the day-one baseline, and requests for a case study and introductions."),
            QA("Goals were hit and the client is considering ending the retainer. Is that a failure?", "Not necessarily — plan the exit well (hire your replacement, hand over, step down to advisory). A great ending produces referrals and often a return later."),
        ),
        example = """
Month 9 at ShiftWell: pipeline goal reached. Quarterly review proposes: (1) next goal — 30% of new ARR from partners; (2) expansion — lead the hiring of a Head of Marketing (+1 day/month for 3 months); (3) then step down to advisory at $3k/month. Maya accepts all three.

Elsewhere — PE exit: at Crewline, the planned end of the engagement was the sale process. In year four, the fractional built the commercial evidence pack, handed the growth engine to a newly hired VP Marketing, and stayed on as an advisor through diligence — the buyer's commercial due diligence interviewed both.
""".trim(),
        exercise = Exercise(
            "Your client hit the goals you set. Write the quarterly review proposal: the next goal, an expansion offer, and the exit path.",
            listOf("Fresh, ambitious goal", "Expansion tied to value", "Graceful exit plan", "Commercially sound"),
        ),
        template = "handover",
        sources = listOf("Alan Weiss — Million Dollar Consulting"),
        withAi = """
Clients may wonder whether AI tools can replace you after the plan is installed. Make the handover include the agent workflows and the people who run them — and step down to advisory where judgment is still needed. A clean handover builds the referral.
""".trim(),
        deeper = """
Renewing, expanding and ending engagements well.

Preventing the three reasons retainers end:
- Goals reached with nothing new: agree the next goals before the current ones are met; the quarterly review is where this happens.
- Weakened relationship: maintain regular, honest contact with the CEO; address tensions early.
- Invisible value: report results in revenue terms monthly; remind the CEO of the baseline.

The quarterly review: baseline vs now, what worked, what didn't, what you'd change, the next quarter's goals and bets, and the right engagement shape for the next phase. This is where renewals and expansions are decided.

Expanding with integrity: propose more scope only where you see value the client wants (a launch, a new segment, a pricing project). Show the expected return. Don't push expansion when the core work isn't fully delivering.

Planning the exit from the start: the best engagements end with a strong internal team or a full-time leader in place. Discuss with the CEO when the company will be ready for a full-time leader, and plan the hire.

The handover: a document covering strategy, plans, numbers, decisions and reasoning, team and agency notes, and open risks; a final review against baseline; introductions to the new leader; and a period of overlap or advisory support.

After you leave: ask for a case study and referrals; stay in touch (quarterly check-ins); many former clients return or refer when circumstances change.

Common mistakes: avoiding the renewal conversation; expansion pitches without results; abrupt endings; poor handovers; and losing touch with former clients.
""".trim(),
        breaks = """
Some clients will leave regardless of results — budget cuts, an acquisition, a new CEO with their own people. Don't treat every departure as a retention failure; make sure the handover is excellent.

Expansion offers can feel opportunistic if they come before value is visible. Propose expansion only where the client already sees results and the next goal is clear.

And hiring your replacement isn't always possible — a company may not be ready to afford a full-time leader. Then a step-down to advisory, with clear owners for each bet, is the responsible exit.
""".trim(),
    ),

    Lesson("del6", "Writing that moves executives", 9, """
Most of a fractional CMO's influence happens in writing: the weekly update, the monthly memo, the board slide, the proposal, the message that changes a CEO's mind. Executives read fast, decide fast and have no patience for build-up. The best structure for them is the opposite of how most people write.

Answer first: the Pyramid Principle. Barbara Minto's method, developed at McKinsey, puts the main point at the top, then groups the supporting arguments beneath it, each backed by evidence. The reader gets the conclusion in the first lines and can go as deep as they need.
- Top: the answer or recommendation, in one or two sentences.
- Middle: three or so supporting points that, together, justify it — distinct from each other and covering the whole case (Minto calls this MECE: mutually exclusive, collectively exhaustive).
- Base: the evidence for each point — numbers, examples, customer quotes.

Introductions with SCQA. To give context without wasting time, Minto suggests a short opening in four moves: Situation (what we all agree on), Complication (what changed or what's wrong), Question (what this raises), Answer (your recommendation). Example: "Pipeline grew 30% this year (S). But two-thirds came from one channel whose costs rose 40% (C). How do we keep growing without that dependency (Q)? Shift 25% of search spend into partners and comparison content over two quarters (A)."

The memo over the deck. Many leadership teams — Amazon famously among them — prefer narrative memos to slide decks for important decisions, because sentences force complete reasoning that bullet points let you skip. For monthly reviews and big decisions, send a short memo (one or two pages) a day ahead, and use the meeting to discuss and decide rather than present.

What executives look for in any document:
- The ask: what decision or action do you need, and by when?
- The money: what it's worth, what it costs, what the risk is.
- The confidence: what you know, what you're assuming, how you'll know if you're wrong.
- The options: what else you considered, and why this one.

Writing rules that make the difference:
- One message per document. If there are two decisions, write two documents.
- Numbers with meaning: "cost per opportunity fell from $1,200 to $840 — 30%, saving $90k a year at current volume" rather than "costs improved significantly".
- Short sentences, plain words, active voice. Cut adjectives that don't carry information.
- Headlines that state conclusions ("Partners now produce our cheapest pipeline"), not topics ("Partner update").
- Bad news at the top, not buried on page three.
""".trim(),
        listOf(
            "Lead with the answer; support it with three distinct points and evidence (Pyramid Principle).",
            "Open with Situation, Complication, Question, Answer.",
            "Send a short memo before decision meetings; state the ask, the money, the confidence and the options.",
        ),
        listOf(
            QA("Your monthly update starts with three paragraphs of activity before the recommendation. What does Minto say?", "Put the answer first, then the grouped supporting points, then evidence — executives may never reach paragraph four."),
            QA("You're proposing to move \$15k a month from search to partners. Draft the opening of the memo.", "Situation: pipeline is on plan this quarter. Complication: non-brand search costs rose 38% while partner opportunities cost about half as much. Question: how do we protect growth as search gets dearer? Answer: move \$15k a month to partners, reviewed at 60 days."),
            QA("Your three supporting points are 'partners are cheap', 'partners close faster' and 'partners are cost-effective'. What's wrong?", "They overlap — two say the same thing — and they miss the risk. MECE points don't overlap and together cover the case: cost and conversion, capacity to absorb the money, and the downside if it fails."),
            QA("Why send a memo instead of presenting slides for a big decision?", "Sentences force complete reasoning, everyone arrives informed, and the meeting is used to decide, not to present."),
            QA("A slide is titled 'Q3 partner update'. Better title?", "A conclusion: 'Partners now produce our cheapest pipeline — $310 per opportunity vs $690 in search.'"),
        ),
        example = """
Before (a typical monthly update): "This month the team launched two campaigns, published six articles, attended a conference and continued work on the website. Search performance was mixed. Partner leads increased. We are monitoring results closely and will report next month."

After (pyramid, with SCQA):
"Recommendation: move $15k a month from non-brand search to the partner programme from next month.
Pipeline is on plan this quarter. But non-brand search costs rose 38% since spring while partner-sourced opportunities cost a third as much and close faster. How do we protect growth as search gets more expensive?
1. Partners are our cheapest source: $310 per opportunity vs $690 in search; win rate 34% vs 19%.
2. The partner programme can absorb more: two partners have asked for co-marketing budget, and both have 300+ ICP clinics we haven't reached.
3. The risk is limited: we keep brand and high-intent search unchanged, and review at 60 days — if partner cost per opportunity rises above $550, we move the money back.
Decision needed by Friday."
""".trim(),
        exercise = Exercise(
            "Take a real (or realistic) recommendation for a company in your niche and write it as a one-page memo to the CEO: answer first, SCQA opening, three MECE supporting points with evidence, the ask, the money, your confidence and the options you rejected.",
            listOf("Answer first, clearly stated", "Distinct, complete supporting points with evidence", "Ask, money, confidence and options covered", "Plain, concise executive writing"),
        ),
        template = "memo",
        sources = listOf("Barbara Minto — The Pyramid Principle", "Amazon — the narrative memo practice (described in Colin Bryar & Bill Carr, Working Backwards)", "William Zinsser — On Writing Well"),
        withAi = """
AI can tighten a memo and check its structure, but it can also produce fluent documents that say nothing. Write the answer and evidence yourself; use AI to cut and check. Executives will increasingly value writing that's clearly the product of a person's judgment.
""".trim(),
        breaks = """
Answer-first can feel abrupt when the audience doesn't yet trust you or strongly holds the opposite view. In those cases, a short reminder of shared goals and the evidence before the recommendation can help — but keep it brief, and still state the recommendation on the first page.

Some cultures and organisations expect more context and relationship-building in writing, or prefer decks. Adapt the format; keep the discipline of a clear point, grouped reasoning and evidence.

MECE is an ideal, not a law. Real business problems overlap; aim for points that don't repeat each other and that cover what matters most, rather than a perfect logical partition.

And a beautifully structured memo can't save a weak recommendation. Structure makes good thinking visible; it also makes bad thinking visible — which is the point.
""".trim(),
        deeper = """
A writing routine for important documents.

1. Before writing, answer three questions in one line each: Who is the reader? What decision or action do I need? What's my answer?
2. Sketch the pyramid: the answer, three supporting points, the evidence for each. If you can't fill a point with evidence, the reasoning isn't ready.
3. Write the SCQA opening and the recommendation first.
4. Write each supporting section, starting with its conclusion as a headline sentence.
5. Edit for length: cut a third. Remove anything the reader doesn't need to decide.
6. Read it as the most sceptical reader (often the CFO): what would they challenge? Add the answer or the evidence.
7. Send it early enough to be read — usually 24 hours before the meeting.

Formats a fractional CMO writes every month:
- The weekly update (five lines): the number vs target, the most important change, progress on bets, risks, decisions needed.
- The monthly memo (one to two pages): results vs plan, what we learned, reallocations, next month's priorities, decisions needed.
- The board page (one slide or half a page): pipeline and revenue by source vs plan, efficiency trend, what changed, next bets.
- The decision memo: for any significant budget, hiring or strategy decision, using the full pyramid and SCQA.

Speaking from the same structure. In meetings and calls, use the same order: say the answer first, then the reasons, then the evidence if asked. It makes you sound clear and confident, and it lets executives interrupt with questions instead of waiting.

Using AI on your writing: helpful for editing, cutting and checking structure; dangerous for substance. Write the answer and the evidence yourself, then use tools to tighten — and check that every number is still right.

Common mistakes: writing to show effort rather than to drive a decision; burying the ask; too many points; numbers without comparison; and sending documents so late nobody reads them.
""".trim(),
    ),

    Lesson("del7", "Leading change", 9, """
Almost every fractional engagement asks people to work differently: new priorities, new channels, new definitions, a new meeting rhythm, someone's favourite programme stopped. Strategy fails far more often in the change than in the plan. A CMO who can lead change gets the plan executed; one who can't produces good documents.

Three well-tested ways to think about it:

1. Kotter's eight steps (from John Kotter's Leading Change): create urgency; build a guiding coalition; form a strategic vision; communicate it widely; remove obstacles; generate short-term wins; sustain acceleration; anchor the change in the culture. His research found most failed changes skip early steps — especially urgency and the coalition — or declare victory too soon.

2. Switch (Chip and Dan Heath): people have a rational side (the Rider) and an emotional side (the Elephant), and they move along a Path. To change behaviour: direct the Rider (be specific about the first steps; point to bright spots where it already works), motivate the Elephant (help people feel why it matters; shrink the change so it feels doable), and shape the Path (change the environment — tools, defaults, meeting agendas — so the new behaviour is the easy one).

3. Transitions (William Bridges): change is the external event; transition is the internal process people go through — an ending (letting go of the old way, often with a sense of loss), a neutral zone (confusion and uncertainty), and a new beginning. Leaders who ignore endings — someone's channel cut, someone's role changed — get quiet resistance.

What this means for a fractional CMO:
- Urgency from evidence: show the cost of the current path in numbers people can't ignore (the diagnostic is your urgency tool).
- A coalition, not a solo act: the CEO visibly behind the change, plus the sales leader and the people whose work changes most.
- Specific first steps: "from Monday, every demo request gets a call within an hour" beats "improve speed to lead".
- Early wins, made visible: share the first results quickly, and credit the people who made them.
- Respect the endings: acknowledge what's being stopped and why it mattered; give people a role in the new way.
- Change the environment: dashboards, meeting agendas, CRM fields and routing rules make new habits stick when your attention is elsewhere.

Because you're part-time, the system has to carry the change on the days you're absent. That's why cadence, owners and visible metrics (Leading the machine track) are change tools as much as management tools.
""".trim(),
        listOf(
            "Build urgency from evidence and a coalition (CEO plus the most affected leaders) before announcing change.",
            "Make first steps specific and change the environment so new behaviour is the easy path.",
            "Acknowledge endings, create visible early wins and credit the people who made them.",
        ),
        listOf(
            QA("You announced a new lead definition by email; three weeks later nobody uses it. Which steps did you skip?", "Urgency, the coalition (sales leader and CEO visibly behind it), specific first steps and changes to the environment (CRM fields, routing, dashboard)."),
            QA("You want sales to adopt a new lead definition. Before announcing anything, what two steps do most failed changes skip?", "Creating urgency (show the cost of the current definition in lost deals) and building a guiding coalition (the sales leader and CEO visibly behind it)."),
            QA("Reps agree the new routing makes sense but keep using the old spreadsheet. What does Switch suggest?", "The Rider is convinced; the Elephant isn't motivated and the Path is too hard. Make it feel doable (one small step), show a rep who benefited, and change the environment — remove the spreadsheet, make the CRM the only route."),
            QA("You're cutting a trade show the events manager loves. What does Bridges suggest?", "Acknowledge the ending and its value, explain why, and give the person a meaningful role in the new approach."),
            QA("Why are early wins critical in a fractional engagement?", "They build belief and momentum, show the change works, and protect it when you're not in the room."),
        ),
        example = """
Crewline, month two: the plan cut three trade shows and asked customer success managers to run upsell plays — a big change for a team that had never sold.

What failed first: an email from the CEO announcing "an upsell programme" with a target. After three weeks, two of nine CSMs had made calls.

What worked:
- Urgency from evidence: a one-page memo showing 40% of new revenue already came from existing customers, unplanned — and what a programme could add to the value creation plan.
- Coalition: the head of customer success co-designed the play; Rachel (operating partner) and the CEO mentioned it in the all-hands.
- Specific first steps: each CSM got a list of ten accounts with a usage trigger and a three-question talk track; a CRM field and a weekly leaderboard made it visible.
- Bright spot: the CSM who'd already closed two upsells ran a 20-minute session on how she did it.
- Ending acknowledged: the events manager moved to running two customer roundtables — the events that actually produced upsell pipeline.
Month four: all nine CSMs active; upsell pipeline back on plan.
""".trim(),
        exercise = Exercise(
            "Pick a change your plan for a company in your niche requires (a new definition, a channel cut, a new team behaviour). Plan how you'd lead it: urgency, coalition, the specific first steps, the environment changes, the endings to acknowledge, and the first win you'll make visible.",
            listOf("Evidence-based urgency and a real coalition", "Specific, small first steps", "Environment changes that make it stick", "Endings and people handled with care"),
        ),
        sources = listOf("John Kotter — Leading Change", "Chip Heath & Dan Heath — Switch", "William Bridges — Managing Transitions"),
        withAi = """
AI adoption is a change like any other — use the same tools: urgency from evidence, a coalition, a first step small enough to try, changes to the environment (the agent built into the workflow, not a separate tool), and respect for what people lose. Pilot with volunteers and let their results do the persuading.
""".trim(),
        breaks = """
Not every change needs a programme. Small adjustments — a new report, a tweak to a process — need a clear explanation and a good reason, not eight steps. Save the full approach for changes that affect how people work, what they own or what they lose.

Urgency can turn into fear. If people feel threatened, they defend the old way harder. Pair urgency with a clear path and a role for them in the new way.

Sometimes resistance is right. People closest to the work may see problems the plan missed. Listen to objections as data before treating them as obstacles; adjust the plan when they're correct.

And as a fractional, you can't drive cultural change alone. If the CEO won't visibly back a change, it will rarely stick — make that support a condition before you start.
""".trim(),
        deeper = """
A change plan on one page (for any significant change in an engagement):
1. The change in one sentence, and the behaviour you want to see.
2. Why: the evidence and the cost of not changing.
3. Who's affected and how: what each group gains and loses.
4. The coalition: who must visibly support it, and what you need from each.
5. First steps: specific, small actions for each group, starting this week.
6. Environment: which tools, defaults, meetings, metrics and incentives change.
7. Early wins: what you'll measure in the first 30 days and how you'll share it.
8. Risks and resistance: what could go wrong, and how you'll respond.

Communicating change:
- Tell people directly affected before anyone else, in person or on a call.
- Explain the why with evidence, what changes for them, what support they'll get, and what stays the same.
- Repeat the message through different channels and people; one announcement is never enough.
- Create two-way channels: questions, concerns, ideas — and respond visibly.

Handling resistance: understand its source — loss (status, skills, a favourite project), disagreement (they think it's wrong), fear (they doubt they can do it), or overload (no capacity). Each needs a different response: acknowledgement and a new role, a real debate with evidence, training and support, or removing other work.

Sustaining change: keep reporting the new metrics in the regular cadence; celebrate progress; fix the systems that pull people back to old habits; and don't declare success too early — Kotter's warning is that many changes fade once attention moves on.

Change in a PE context: changes often come fast after an acquisition, and people may fear for their jobs. Be honest about what you know and don't know, don't promise what you can't control, and focus on what each person can influence.

Common mistakes: announcing instead of leading; ignoring the people who lose something; vague direction; no early wins; and assuming the change has stuck because the first month went well.
""".trim(),
    ),

    Lesson("del8", "The fully remote fractional CMO", 9, """
Most of this course works the same over video, but being fully remote changes how you win trust, read a company and lead people. Done well, remote is an advantage: you can serve the best clients for your niche wherever they are, protect deep-work time, and run a leaner practice. Done badly, you become the consultant who sends documents nobody acts on.

What you lose, and how to replace it:
- Hallway signals. You won't overhear the sales team's frustration or notice who the CEO really listens to. Replace them deliberately: one-to-ones with people two levels down, listening to recorded sales calls every week, reading the team's public channels, and asking every new contact "who else should I talk to?"
- Ambient trust. In an office, trust builds from being seen. Remotely, it builds from reliability you can see: a written update every Friday, answers within the response time you promised, being first with bad news, and doing what you said by when you said.
- Presence in the moments that matter. Kickoff, the strategy session, a board meeting, a tense quarter. Decide which of these warrant travel (billed to the client, agreed in the contract) and be excellent on video for the rest.

Winning clients remotely. Buyers who'll never meet you lean harder on proof: case studies with numbers, references they can call, and how clearly you think on a video call. Run discovery like a working session — camera on, their funnel or dashboard shared on screen, notes in a shared document — so they experience your thinking, not just your talk.

Managing the CEO remotely: shorter, more frequent contact beats a long monthly meeting. A weekly 30-minute one-to-one on video, the Friday written update (progress, risks, decisions needed), and a rule that nothing important reaches them first through a dashboard or a third party.

Leading a team you rarely meet:
- Work in public: decisions, briefs and feedback in shared channels and documents, not private messages.
- A shared rhythm: a Monday plan and a Friday wins-and-blockers post; one live team meeting a week inside everyone's working hours.
- Brief richly: a short recorded video walking through a brief carries tone and reasoning that text loses.
- Fortnightly one-to-ones on camera with each person you lead, and praise in public channels.

Time zones. Agree an overlap window of at least two or three hours with each client and put it, with your response times, in the agreement. Use the rest of your day for deep work — the remote fractional's biggest advantage.

Working across borders. Many remote fractionals serve clients in other countries. Check, with an accountant and once with a lawyer:
- Tax on your services: for business clients, VAT or GST on cross-border services is often handled by the client under a reverse charge (in the EU and UK, for example), but rules differ by country; some countries withhold tax on payments to foreign providers.
- Contracts: governing law, the currency you invoice in and who bears exchange-rate risk, and payment terms.
- Contractor status under the client's local rules, not just yours.
- Data: if you access personal data from a client in the EU or UK while based elsewhere, that's an international data transfer, which needs proper safeguards (often standard contractual clauses).

Security: use client-provided accounts with multi-factor sign-in where possible, keep each client in a separate browser profile or workspace, and never move client data into personal tools.
""".trim(),
        listOf(
            "Replace hallway signals deliberately: skip-level one-to-ones, recorded calls, public channels.",
            "Build trust through visible reliability: Friday written update, response times kept, bad news first.",
            "Agree overlap hours, travel and cross-border terms in the contract.",
        ),
        listOf(
            QA("Three months into a remote engagement, the CEO says the sales team 'doesn't trust marketing' — news to you. What did you miss, and what do you change?", "You lost the hallway: nobody told you because you weren't there to overhear. Start fortnightly one-to-ones with two sales reps, listen to recorded sales calls weekly, join the sales channel, and ask the sales leader directly what would make marketing's leads worth trusting."),
            QA("A PE-backed prospect asks if you'll be on site for the first 100 days. You're fully remote. What do you offer?", "Be specific about presence instead of apologising for distance: an in-person kickoff and strategy session (travel billed), in-person or video attendance at board meetings, a weekly video one-to-one with the CEO, and the written cadence. Show a reference from a remote engagement with a PE-backed company."),
            QA("Your client is eight hours behind you. Urgent questions arrive in your evening and wait until your morning. What do you set up?", "An agreed overlap window (two or three hours) for live work, a clear rule for what counts as urgent and how to reach you, and a named internal owner with authority to decide routine questions — all written into the working agreement. The rest of your day is protected deep work."),
            QA("You lead a marketer and an agency you've never met. Briefs keep coming back wrong. What do you change?", "Brief richer and earlier: a short recorded walkthrough of each brief with the reasoning and an example of good, a written version in the shared channel, and a quick check-in after day one of the work. Most remote misfires are briefs that lost their context in text."),
            QA("A German client offers you work through your company in another country. What do you check before invoicing?", "Who accounts for VAT (usually the client, under the EU reverse charge for business services — check with an accountant), the governing law and currency of the contract, contractor status under the client's rules, and how you'll access their customer data lawfully from outside the EU (an international transfer needing safeguards)."),
        ),
        example = """
Sam, a fully remote fractional CMO, serves two US clients (Eastern time) and one UK client from a time zone that overlaps with both by a few hours.

Working agreement in every contract: overlap window 14:00–17:00 Sam's time for live work; replies within the same business day; urgent issues by phone only for named situations; two in-person visits a year per client (kickoff and annual planning), travel billed at cost.

Rhythm per client: weekly 30-minute CEO one-to-one on video; Friday written update (progress, risks, decisions needed, three lines each); a 45-minute team meeting inside everyone's hours; fortnightly one-to-ones with each person she leads; recorded walkthroughs for every brief; all decisions in a public channel and the decision log.

Signals she builds on purpose: two sales calls listened to each week per client, a monthly 20-minute chat with a sales rep and a customer success lead, and an anonymous two-question pulse to the marketing team each quarter.

Result: renewals on all three retainers; the UK client's CEO said the Friday update was "the most reliable thing in my week". The one miss: she found out about a reorganisation in the US client's sales team from LinkedIn. She now asks the CEO at every one-to-one, "What's changing in the company that I wouldn't see from here?"
""".trim(),
        exercise = Exercise(
            "Write your remote working agreement for a new client: overlap hours and response times, the meeting and written rhythm with the CEO and team, how you'll replace hallway signals, which moments justify travel, and the cross-border points you'll check (tax, contract, data, status).",
            listOf("Clear hours and response times", "Trust-building rhythm with the CEO", "Deliberate replacement for hallway signals", "Cross-border risks covered"),
        ),
        template = "remote",
        sources = listOf("Matt Mullenweg & Automattic — writing on distributed work", "GitLab — The Remote Playbook (handbook-first, asynchronous work)", "European Commission — VAT rules for business-to-business services (reverse charge)", "European Data Protection Board — guidance on international data transfers"),
        withAi = """
Remote work produces a written record of almost everything — meetings, channels, documents — which makes it ideal for agents. Have one summarise each client's week from meeting transcripts and channels, flag decisions that weren't logged, and list questions waiting on you, so you start each client day fully briefed. Get each client's consent for recording and transcription, and keep every client's agent workspace separate.
""".trim(),
        checked = "2026-12-12",
        breaks = """
Some engagements genuinely need presence: a turnaround where the team is demoralised, a founder who decides only in person, a culture that distrusts outsiders on video. Spot them in qualification and either agree regular travel or pass.

Over-documenting is the remote failure mode. If your updates are long, nobody reads them; three lines per heading is enough. Writing should replace meetings, not add to them.

And cross-border rules change and vary widely. Treat the tax, data and contract points here as a checklist for advice, not the advice itself.
""".trim(),
    ),
))
