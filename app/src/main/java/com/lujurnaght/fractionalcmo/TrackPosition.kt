package com.lujurnaght.fractionalcmo

/** Track: Positioning & strategy. Where the company wins, and what it stops doing. */
val POSITION = Track("position", "Positioning & strategy", "Customer truth, positioning, messaging, pricing, and real choices.", listOf(

    Lesson("pos4", "Customer research that finds the truth", 7, """
Every positioning and strategy decision rests on one thing: why customers actually buy. Companies usually don't know — they know why they think customers buy.

Rob Fitzpatrick's The Mom Test sets the rules for interviews: talk about their life, not your product; ask about specific past events, not opinions about the future; and talk less. "Would you use a feature that…?" produces polite lies. "Tell me about the last time you had to schedule a new practitioner — what happened?" produces truth.

Bob Moesta's switch interview (Jobs to Be Done) reconstructs the moment a customer switched to you. Map the four forces of progress:
- Push: what was going wrong with the old way.
- Pull: what attracted them to the new solution.
- Anxiety: what worried them about switching.
- Habit: what kept them attached to the old way.
Positioning amplifies push and pull; onboarding and proof reduce anxiety and habit.

Who to interview: recent wins (last 90 days, while they remember), losses (why someone else or nothing won), and churned customers (what promise wasn't kept). Six to ten interviews usually reveal the main patterns.

Record the exact words. "We were drowning in double bookings" is a homepage headline; "operational efficiency" is not. Customer language beats marketing language every time.
""".trim(),
        listOf(
            "Ask about specific past events, never hypothetical futures.",
            "Map push, pull, anxiety and habit for every switch.",
            "Collect customers' exact words for messaging.",
        ),
        listOf(
            QA("Your customer interview opens with, 'Would you use a feature that…?' Which Mom Test rule are you breaking, and what are the three rules?", "Asking about your idea. The rules: talk about their life, ask about specific past events, and talk less."),
            QA("A switch interview reveals: a broken spreadsheet, a friend's recommendation, fear of migration, and 'we've always done it this way'. Name the four forces.", "Push of the situation, pull of the new, anxiety about the new, habit of the present."),
            QA("You can only do eight interviews. Whom do you pick?", "Recent wins, recent losses and recently churned customers — not long-time fans."),
            QA("A customer says, 'I'd definitely pay more for better reporting.' How much weight do you give it?", "Almost none — it's an opinion about the future. Ask about the last time reporting cost them something and what they did about it."),
        ),
        example = """
Bad question: "Would you pay more for automated reminders?"
Good question: "Walk me through the week you decided to look for new scheduling software."
Answer: "Two practitioners were booked into the same room twice in one week. A patient walked out. My office manager said she was quitting if we didn't fix it."
Push: double bookings and staff burnout. That's the message — not "smart scheduling".

Elsewhere — Northline (DTC): switch interviews with ten recent first-time buyers. Push: "My last jacket's zip broke on a trail in the rain." Pull: a friend's Northline jacket had lasted five winters. Anxiety: "Will it fit? Returns are a pain." Habit: "I always bought from the big outdoor store." Result: the homepage led with durability ("built for the long way round" now backed by a 5-year zip guarantee) and a fit finder plus free returns to reduce anxiety. First-order conversion rose 19%.
""".trim(),
        exercise = Exercise(
            "Write a 6-question switch-interview guide for a recent customer of a company in your niche, with at least one question per force of progress.",
            listOf("Past-event questions, no hypotheticals", "Covers all four forces", "Natural and open", "Would surface usable language"),
        ),
        sources = listOf("Rob Fitzpatrick — The Mom Test", "Bob Moesta — Demand-Side Sales 101", "Clayton Christensen — Competing Against Luck"),
        breaks = """
In B2B with a handful of very large customers, six to ten interviews may be your whole customer base — and each relationship is precious. Coordinate with the account owners, keep it short, and don't let research feel like a sales call.

Interviews tell you why people bought; they're weaker at telling you how many people share that reason. Once interviews reveal the patterns, size them with a short survey or with CRM data before betting the positioning on one memorable quote.

And some buyers can't reconstruct their decision honestly — a committee decision, or a choice made by a predecessor. Interview several members of the buying group, and treat any single account's story as one data point.
""".trim(),
    ),

    Lesson("pos1", "Positioning is context", 7, """
April Dunford defines positioning as the context that makes a product's value obvious to the right customers. Her five components:

1. Competitive alternatives — what customers would do if you didn't exist (often a spreadsheet, an agency, or nothing).
2. Unique attributes — capabilities you have that the alternatives don't.
3. Value — what those attributes enable for customers, with proof.
4. Best-fit customers — who cares most about that value, and why.
5. Market category — the frame that makes the value obvious at a glance.

Work in that order. Start from the real alternatives (from your interviews), not from your feature list.

Dunford describes three positioning styles:
- Head to head: win in an existing category, as leader or challenger — only viable if you can genuinely win there.
- Big fish, small pond: dominate a subsegment of an existing category ("scheduling for multi-practitioner clinics").
- Create a new game: define a new category — powerful but slow and expensive; rarely right for a company at your clients' stage.

Most fractional clients should go "big fish, small pond". It focuses spend and makes sales easier quickly.

Symptoms of broken positioning: each salesperson pitches differently, long cycles, losing to "do nothing", constant price pressure, and a homepage that could belong to any competitor.
""".trim(),
        listOf(
            "Build positioning from the real alternatives customers name.",
            "Default to big fish, small pond for growth-stage clients.",
            "Check whether the homepage could belong to a competitor.",
        ),
        listOf(
            QA("A client's positioning workshop starts with 'what makes us great?' What should it start with, and what are Dunford's five components?", "Competitive alternatives first. The five: alternatives, unique attributes, value, best-fit customers, market category."),
            QA("A \$2M challenger in a market dominated by a giant asks how to position. Which of Dunford's three styles fits best?", "Usually big fish, small pond — own a subsegment — rather than head-to-head or creating a new game."),
            QA("Four reps pitch four ways, deals drag, and they lose to 'do nothing'. Diagnosis?", "Broken positioning: inconsistent pitches, long cycles, losses to no decision, price pressure and a generic homepage are the symptoms."),
            QA("Your client's homepage headline would work equally well for its two main competitors. What does that tell you?", "Positioning is broken or unexpressed: the unique attributes and value aren't on the page. Go back to alternatives → attributes → value → best-fit customers."),
        ),
        example = """
ShiftWell, before: "Smart scheduling software for healthcare." (Head to head with giants.)
After (big fish, small pond):
Alternatives: shared Google Calendar + receptionist; generic scheduling tools.
Unique: room-and-practitioner matching; insurance-aware booking.
Value: no double bookings; 6 hours a week of admin saved per front desk (customer data).
Best fit: clinics with 5–30 practitioners sharing rooms.
Category: "scheduling for multi-practitioner clinics".

Elsewhere — Crewline (field-service software): alternatives buyers named were spreadsheets plus a dispatcher, and two big horizontal platforms. Unique: built for commercial HVAC and plumbing jobs (multi-visit maintenance contracts, compliance certificates). Value: 22% fewer missed maintenance visits (customer data). Best fit: commercial contractors with 20–200 technicians. Category: "field-service software for commercial trades" — big fish, small pond against platforms built for residential jobs.
""".trim(),
        exercise = Exercise(
            "Write Dunford's five components for a company in your niche (real or typical), and state which of the three styles it should use and why.",
            listOf("Real alternatives, not competitors only", "Attributes tied to value with proof", "Sharp best-fit customer", "Style choice justified"),
        ),
        template = "positioning",
        sources = listOf("April Dunford — Obviously Awesome", "April Dunford — Sales Pitch"),
        breaks = """
If the company already leads a category buyers understand, head-to-head positioning is often right — narrowing to a subsegment would give away ground it already owns. Big fish, small pond is the default for challengers, not leaders.

Positioning work needs real customer evidence. Running Dunford's five components in a workshop without interviews or win/loss data produces the leadership team's beliefs, neatly formatted. If you have no evidence yet, the first output is a hypothesis to test, not a new homepage.

And positioning can't fix a product with no unique attributes. If the honest answer to 'what can we do that alternatives can't?' is 'nothing', the problem belongs to product strategy, and the marketing job is to say so.
""".trim(),
    ),

    Lesson("pos2", "An ICP that actually filters", 5, """
An ideal customer profile is a filter that makes the company say no to revenue. If it doesn't exclude anyone, it's a persona, not an ICP.

Combine three layers:
- Firmographics: size, industry, geography, tech stack, stage.
- Situation: triggers and conditions that make them ready (growth, a new leader, a failed tool, regulation).
- Pain: the specific problem you solve better than the alternatives.

Build it from data. Rank current customers by retention, expansion, sales-cycle speed and margin. Look at what the top 20% share — and what the bottom 20% share. The best customers are the ones who stay, grow and refer, not the famous logos.

Write the anti-ICP: who to stop selling to and why. It's often the most valuable part: it frees sales time and makes forecasts honest.

Then operationalise: a scored target account list, qualifying questions on forms and in calls, and messaging written for the ICP only. Review it every two quarters as the product and market change.
""".trim(),
        listOf(
            "Rank customers by retention, expansion, speed and margin before defining the ICP.",
            "Write an anti-ICP alongside every ICP.",
            "Put the ICP into forms, scoring and messaging.",
        ),
        listOf(
            QA("A client's ICP is 'mid-sized healthcare companies'. What two layers are missing?", "Situation (the trigger that makes them buy now) and pain — firmographics alone don't make an ICP."),
            QA("With 300 customers in the CRM, how do you find the real ICP?", "Compare what the top and bottom customers share on retention, expansion, sales speed and margin."),
            QA("Sales resists writing an anti-ICP. What's the business case?", "It frees sales time from deals that rarely close or quickly churn, and makes forecasts honest."),
            QA("Sales pushes back: 'If we stop selling to small clinics, we'll miss our number this quarter.' How do you handle the anti-ICP?", "Phase it: route small clinics to self-serve or a lighter motion now, show the win-rate and churn data, and agree a quarter-by-quarter shift — don't switch off revenue overnight."),
        ),
        example = """
ShiftWell top 20% of customers: 8–25 practitioners, physiotherapy or multi-discipline, an office manager who owns scheduling, previously on shared calendars. Average expansion 140% in year two.
Bottom 20%: solo or 2-person practices, price-shopping, churn within 9 months.
ICP: multi-discipline clinics with 5–30 practitioners and an office manager. Anti-ICP: practices under 5 practitioners.

Elsewhere — Northline (DTC): the 'ICP' was a customer segment, not a firmographic: buyers whose first purchase was a technical shell (not a sale item) had a 12-month repeat rate of 46% vs 19% for sale-first buyers. Anti-ICP: discount-code hunters from coupon sites. Action: prospecting creative built around technical pieces and trail use; coupon-site affiliates cut.
""".trim(),
        exercise = Exercise(
            "Write the ICP and anti-ICP for a company in your niche, with the three layers, and two qualifying questions to put on its demo form.",
            listOf("All three layers specific", "Anti-ICP that frees real time", "Data-driven reasoning", "Practical form questions"),
        ),
        template = "positioning",
        sources = listOf("April Dunford — Obviously Awesome (best-fit customers)", "Geoffrey Moore — Crossing the Chasm (beachhead segment)"),
        breaks = """
An ICP built only from current customers inherits the company's past strategy. If the business is deliberately moving upmarket or into a new segment, the best future customers may look nothing like today's top 20%. Use data for the core, and a reasoned hypothesis for the new segment.

With fewer than about 30 customers, 'top 20% vs bottom 20%' compares a handful of accounts — anecdotes, not patterns. Combine the data with interviews and be ready to revise quickly.

And an anti-ICP is a targeting decision, not a rule against ever selling to them. If a poor-fit customer arrives inbound and can be served cheaply (self-serve, partner), take the revenue — just don't spend sales time and marketing money chasing them.
""".trim(),
    ),

    Lesson("pos5", "From positioning to messaging", 6, """
Positioning is the strategy; messaging is how it's said. Most companies skip straight to clever copy and wonder why nothing lands.

Build a messaging hierarchy:
1. The core value proposition — one sentence: for whom, what outcome, unlike what alternative.
2. Three pillars — the main reasons to believe, each tied to a unique attribute.
3. Proof for each pillar — numbers, customer quotes, logos, demos.
4. Objection handling — the anxieties from your customer research, answered.

Geoffrey Moore's positioning statement is a useful scaffold: "For [target customer] who [need], [product] is a [category] that [key benefit]. Unlike [alternative], we [key differentiator]." It's an internal tool, not copy.

Then translate into the homepage in this order: headline (the outcome in the customer's words), subheadline (for whom and how), proof right away, the three pillars, objections, a clear call to action.

Test messages before scaling them: run the headline variants as ads to the ICP, use them in outbound subject lines, or show them to five customers and ask what they think the company does. If they can't say it back to you, rewrite.

Every channel should then use the same hierarchy. Consistency is what turns messages into memory.
""".trim(),
        listOf(
            "Write the hierarchy: value proposition, three pillars, proof, objections.",
            "Use customers' words for the headline.",
            "Test messages cheaply before scaling them.",
        ),
        listOf(
            QA("The homepage lists twelve features. What structure should the messaging have instead?", "A value proposition, three supporting pillars, proof for each, and objection handling."),
            QA("Write the skeleton you'd use to force a crisp positioning statement for a new client.", "Moore's: For [target] who [need], [product] is a [category] that [benefit]. Unlike [alternative], we [differentiator]."),
            QA("You've rewritten the homepage. What's the cheapest test before launch?", "Show it to five customers and ask them to say what the company does — if answers vary, the message isn't landing."),
            QA("Five customers read the new homepage and describe the company five different ways. What next?", "The message isn't landing: simplify to one value proposition in customer language, put proof right under it, and test again before scaling."),
        ),
        example = """
Value proposition: "No more double bookings for clinics with shared rooms."
Pillars: (1) Room-and-practitioner matching → zero double bookings. (2) Insurance-aware booking → fewer claim rejections. (3) 1-day setup → live before next Monday.
Proof: "We went from 9 double bookings a month to none." — Office manager, 14-practitioner physio clinic.
Homepage headline: "Stop double-booking your treatment rooms."

Elsewhere — Crewline: value proposition "Never miss a maintenance visit on a commercial contract." Pillars: (1) contract-aware scheduling → 22% fewer missed visits; (2) compliance certificates generated on site → audits passed without paper chasing; (3) live in two weeks with your existing job data. Proof: "We used to lose one contract a quarter over missed visits. Not since." — operations director, 85-technician HVAC contractor.
""".trim(),
        exercise = Exercise(
            "Write a messaging hierarchy for a company in your niche: value proposition, three pillars with proof, one objection answered, and the homepage headline.",
            listOf("Value proposition is specific and outcome-led", "Pillars tied to real differentiators", "Credible proof", "Headline in customer language"),
        ),
        sources = listOf("April Dunford — Sales Pitch", "Geoffrey Moore — Crossing the Chasm", "Donald Miller — Building a StoryBrand"),
        breaks = """
Messaging hierarchies can produce copy that's technically correct and emotionally dead. The hierarchy is the internal skeleton; the words on the page still need a writer who can make a tired office manager feel understood.

Testing headlines as ads tests clicks, not understanding or buying. A clickbait-ish headline can win the ad test and lose on the page. Look at downstream conversion, not just click-through.

And in some categories, the buyer and the user hear different messages: the CFO wants cost and risk, the user wants an easier day. One hierarchy can hold both, but the homepage may need a path for each rather than one line for everyone.
""".trim(),
    ),

    Lesson("pos6", "Pricing and packaging are marketing", 6, """
Pricing is the most powerful growth lever most companies barely touch. A small price improvement drops straight to profit, and packaging shapes who buys and how they grow.

Principles worth knowing:
- Value metric: charge on the unit that grows with customer value (per practitioner, per transaction, per seat) so revenue expands as customers succeed.
- Good-better-best: three tiers, each for a distinct segment. The middle should be the obvious choice; the top anchors it.
- Fences: features that separate tiers by segment need (integrations, permissions, support) rather than crippling the product.
- Willingness to pay: ask customers in research ("At what price would this be too expensive to consider? So cheap you'd doubt the quality?") — Van Westendorp's price sensitivity questions — or test with real offers.

Madhavan Ramanujam's Monetizing Innovation argues for designing the product around the price: understand willingness to pay before building, not after.

As a fractional CMO you often won't own pricing, but you should raise it. When positioning moves upmarket, pricing usually lags behind — and the mismatch quietly kills conversion or margin.

Change pricing carefully: grandfather existing customers or give long notice, test with new customers first, and train sales on the "why" before launch.
""".trim(),
        listOf(
            "Find the value metric that grows with customer success.",
            "Design three tiers for three segments, middle as the obvious pick.",
            "Test pricing on new customers first; grandfather existing ones.",
        ),
        listOf(
            QA("A SaaS client charges a flat fee while customers grow from 5 to 50 users. What's missing in the pricing?", "A value metric — a pricing unit that grows with the customer's value, so revenue expands as they succeed."),
            QA("Most customers pick the cheapest of three tiers. What design rule is probably broken?", "Each tier should serve a distinct segment and the middle should be the obvious choice — the tiers probably differ by features nobody values."),
            QA("You need a quick read on willingness to pay. What four questions does Van Westendorp ask?", "At what price it's too expensive, too cheap to trust, expensive but acceptable, and a bargain."),
            QA("A client wants to cut prices 20% to win more deals. What do you check first?", "Win/loss reasons and discounting: are deals lost on price, or on value and fit? Cutting list price rarely fixes a value or targeting problem and drops straight off margin."),
        ),
        example = """
ShiftWell before: one plan, $450/month flat.
After: per-practitioner pricing — Essentials $29/practitioner (scheduling), Clinic $45 (rooms + insurance-aware booking, most popular), Group $65 (multi-location, permissions, priority support).
A 14-practitioner clinic on Clinic: $630/month — more revenue from the best-fit customers, cheaper entry for small ones, and automatic expansion as clinics hire.

Elsewhere — Northline (DTC): instead of discounting, good-better-best within a product line — the Trail shell ($180), the Ridge shell ($260, most popular), the Summit shell ($390, anchor). Bundles (shell + midlayer) lifted AOV from $96 to $121, which moved first-order contribution above zero after ad cost.
""".trim(),
        exercise = Exercise(
            "For a company in your niche, propose a value metric and three tiers (names, prices, who each is for, the fences), and how you'd test it.",
            listOf("Value metric grows with customer value", "Tiers map to segments", "Sensible fences", "Careful test plan"),
        ),
        sources = listOf("Madhavan Ramanujam & Georg Tacke — Monetizing Innovation", "Patrick Campbell / ProfitWell — pricing research"),
        breaks = """
Value-based pricing assumes buyers can perceive the value. In immature categories, or where the outcome is hard to measure, buyers anchor on competitors' prices or on cost. Do the education and proof work first, or price close to the visible alternatives.

Three tiers aren't sacred. Some products are better with one simple price (clarity wins), or with usage-based pricing and no tiers. Choose the structure that matches how customers get value, not a template.

And changing prices for existing customers is a retention decision as much as a pricing one. A well-designed new price list can still cause churn if it's communicated badly. Grandfather, give notice, and tie any increase to delivered value.
""".trim(),
    ),

    Lesson("pos7", "Competing without a feature war", 5, """
Competitors aren't the enemy you think. Most deals are lost to indecision or the status quo, and feature wars just make everyone look the same.

Know the competitive landscape in three layers: direct competitors (same category), indirect alternatives (other ways to solve the job), and the status quo (doing nothing or doing it manually).

Compete on your chosen ground. If your positioning is "big fish, small pond", reframe every comparison around the segment's specific needs, where you win. Don't follow a competitor's roadmap or messaging.

Build battlecards for sales: for each main competitor — when we win, when we lose, their claims and our honest answers, landmines (questions that expose their weakness), and proof. Keep them updated from win/loss interviews.

Win/loss analysis is the competitive intelligence that matters most. Interview buyers after decisions (won or lost), ideally through a neutral person, and look for patterns: where we're losing, to whom, and why.

And never trash competitors publicly. It lowers trust. Be precise and fair; let the comparison do the work.
""".trim(),
        listOf(
            "Map direct competitors, indirect alternatives and the status quo.",
            "Build battlecards from win/loss interviews.",
            "Reframe comparisons around your segment's needs.",
        ),
        listOf(
            QA("A client's competitive slide lists only three rival vendors. What two layers are missing?", "Indirect alternatives and the status quo (doing nothing / spreadsheets) — often the biggest competitor."),
            QA("Sales asks for a battlecard against the main rival. What goes in it?", "When we win and lose, their claims with our answers, landmine questions, and proof."),
            QA("You have budget for one competitive research method. Which gives the most value?", "Win/loss interviews with recent buyers."),
            QA("Win/loss shows 60% of lost deals go to 'no decision'. Where should competitive effort go?", "Into the status quo: sharper cost-of-inaction, a smaller first step, and risk reversal (JOLT) — not more battlecards against named competitors."),
        ),
        example = """
Battlecard — ShiftWell vs BigScheduler.
We win: clinics with shared rooms and 5–30 practitioners.
We lose: single-practitioner practices (they're cheaper) and hospital groups (they integrate with the EHR).
Their claim: "All-in-one platform." Our answer: "For clinics with shared rooms, the scheduling engine is the product — ask them how they prevent room double bookings."
Landmine: "Can you show me how two practitioners sharing one room are scheduled?"

Elsewhere — Northline (DTC): the real competitor wasn't another brand, it was 'keep wearing the old jacket'. Battlecard equivalent: content on when a shell actually needs replacing, a repair service that earned trust, and a trade-in credit. Repeat customers from trade-ins became the most loyal segment.
""".trim(),
        exercise = Exercise(
            "Write a battlecard for a company in your niche against its main competitor: when we win, when we lose, their main claim and our answer, one landmine question.",
            listOf("Honest win/lose conditions", "Sharp answer to their claim", "Effective landmine", "Fair, not trash talk"),
        ),
        sources = listOf("April Dunford — Obviously Awesome", "Matthew Dixon & Ted McKenna — The JOLT Effect (status quo)"),
        breaks = """
Sometimes a feature gap really is losing deals — a missing integration that's a hard requirement. Telling sales to 'reframe' won't help; the honest move is to bring the evidence to product and, meanwhile, disqualify those deals early.

Neutral win/loss interviews can be expensive for small companies. Doing them yourself is fine, as long as you're not the person who sold the deal, and you ask about the decision, not the salesperson.

And 'never trash competitors' doesn't mean never compare. In categories where buyers actively compare, an honest comparison page that admits where the competitor is better often wins more trust — and more of the deals you should win.
""".trim(),
    ),

    Lesson("pos3", "Strategy is choosing", 6, """
Richard Rumelt's kernel of good strategy has three parts:
1. A diagnosis that defines the challenge and simplifies the complexity.
2. A guiding policy — the overall approach for dealing with it.
3. Coherent actions that reinforce each other.

Bad strategy, in Rumelt's terms, is fluff (buzzwords), failure to face the challenge, mistaking goals for strategy ("grow 50%"), and bad objectives (a long list of everything).

A marketing strategy that says yes to every channel, segment and idea is a wish list. Real strategy concentrates resources where they create an advantage — and says out loud what the company will stop doing.

Fit it on one page:
- Diagnosis: the challenge, with evidence.
- Guiding policy: the approach, in one or two sentences.
- Bets: two or three coherent actions, each with an owner, budget and metric.
- What we stop: the activities that don't serve the policy.
- Measures and checkpoints: how and when you'll know.

CEOs and boards trust a plan they can read in two minutes and argue with. They distrust forty slides. Your value is the courage to choose — and the clarity to explain why.
""".trim(),
        listOf(
            "Write diagnosis, guiding policy and coherent actions — in that order.",
            "Always include a 'what we stop' list.",
            "Keep the strategy to one page.",
        ),
        listOf(
            QA("A plan says 'grow 40%' and lists twelve initiatives. Using Rumelt's kernel, what's missing?", "A diagnosis of the real challenge and a guiding policy; then a few coherent actions instead of twelve."),
            QA("A strategy deck is full of buzzwords and ambitious targets but never names the obstacle. Which marks of bad strategy is it showing?", "Fluff, failure to face the challenge, goals mistaken for strategy, and bad objectives."),
            QA("How do you know a one-page strategy is real?", "It says clearly what the company will not do."),
            QA("The CEO's 'strategy' is: grow 50%, launch in two markets, and improve the brand. What's missing?", "A diagnosis and a guiding policy — that's a list of goals. Rumelt's test: what's the challenge, what's the approach, and what will we stop?"),
        ),
        example = """
Diagnosis: growth is flat because demand comes from clinics too small to afford us, and our message doesn't speak to the clinics that do.
Guiding policy: become the obvious choice for multi-practitioner clinics with shared rooms.
Bets: ICP-qualified demand gen (owner: Sara, $20k/q); homepage and sales narrative rebuilt around double bookings (owner: CMO); partner channel with practice-management vendors (owner: CEO, $10k/q).
Stop: generic Google Ads to "clinic software", the webinar series, the TikTok experiment.

Elsewhere — Crewline (PE): Diagnosis: growth is capped because spend is spread across nine channels and the 40% of new revenue coming from existing customers has no programme. Guiding policy: grow from the installed base and two proven channels, fund it by cutting what doesn't produce pipeline. Bets: installed-base upsell; partner programme; comparison-page SEO. Stop: three trade shows, display, newsletter sponsorships.
""".trim(),
        exercise = Exercise(
            "Write a one-page strategy for a company in your niche: diagnosis, guiding policy, three bets (owner, budget, metric), what you stop, and checkpoints.",
            listOf("Diagnosis faces the real challenge", "Policy is a clear choice", "Bets are coherent", "Credible 'stop' list"),
        ),
        template = "strategy",
        sources = listOf("Richard Rumelt — Good Strategy Bad Strategy", "A.G. Lafley & Roger Martin — Playing to Win"),
        breaks = """
In genuinely uncertain situations — a new market, a new category — a confident one-page strategy can be false precision. Use the kernel, but frame the bets as experiments with explicit learning goals and decision dates.

A strategy the leadership team didn't help build is easy to sign and easy to ignore. The one page is the output; the debate that produced it is what makes people follow it. Build it with the CEO and key leaders, not for them.

And 'say what you stop' can be politically impossible in week three. Sometimes you name the stop list now and phase it, starting with what nobody will defend.
""".trim(),
    ),
))
