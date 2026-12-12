package com.lujurnaght.fractionalcmo

/** Track: Positioning & strategy. Where the company wins, and what it stops doing. */
val POSITION = Track("position", "Positioning & strategy", "Customer truth, positioning, messaging, pricing, and real choices.", listOf(

    Lesson("pos4", "Customer research that finds the truth", 9, """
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
            QA("A switch interview: their spreadsheet double-booked a room twice in a week; a friend praised a tool; they're scared of migrating 4,000 appointments; and the office manager 'knows the spreadsheet'. Which force is the deal most likely to die on, and what do you put on the website?", "Anxiety about the new — migration fear — plus habit. Push and pull are already strong. Lead with a migration promise: 'we move your appointments for you in a weekend, free', with a named customer who did it."),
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
        withAi = """
Use agents to transcribe interviews and pull every quote that mentions a trigger, an alternative or a fear into a forces grid — then read three full transcripts yourself before trusting it. Summaries flatten the anxiety and habit forces, because people express them indirectly (hesitation, jokes, 'we'd have to retrain everyone'), and those are exactly the forces deals die on. Never let an AI conduct the interview: people don't tell a bot what they tell a curious person.
""".trim(),
        deeper = """
Running a switch interview, step by step.

1. Recruit: recent buyers (last 90 days) while the decision is fresh, plus recent losses and churned customers. Offer a gift card or donation; keep it to 30–45 minutes. Have someone other than the salesperson run it.
2. Start at the first thought: 'When did you first realise something had to change? What was happening that day?' Then walk forward through the timeline: first thought → passive looking → active looking → deciding → first use.
3. Dig for specifics at every step: who was involved, what they compared, what almost stopped them, what they did instead in the meantime. 'Tell me about the last time…' beats 'Do you usually…?'
4. Listen for the four forces: the push (what was broken), the pull (what attracted them), the anxieties (what they feared about switching), and the habits (what kept them with the old way).
5. Close by asking what they'd tell a peer considering the same move, in their own words — that line often becomes copy.

Analysing interviews. After each one, write a one-page summary: trigger, timeline, forces, alternatives considered, the words they used. After six to ten, look for repeated triggers and anxieties. Patterns that appear in at least a third of interviews are strong enough to act on; single dramatic stories are not.

Turning research into action. Pushes become messaging and targeting (lead with the pain buyers actually felt). Pulls become proof (show the outcome they hoped for). Anxieties become objection handling and risk reversal (migration help, guarantees, references). Habits become the 'do nothing' battlecard (the cost of staying put). Triggers become outreach timing.

Common mistakes: interviewing only happy customers; leading questions ('Was it the AI features that convinced you?'); letting the interview drift into a product feedback session; and summarising in your words instead of theirs.
""".trim(),
        breaks = """
In B2B with a handful of very large customers, six to ten interviews may be your whole customer base — and each relationship is precious. Coordinate with the account owners, keep it short, and don't let research feel like a sales call.

Interviews tell you why people bought; they're weaker at telling you how many people share that reason. Once interviews reveal the patterns, size them with a short survey or with CRM data before betting the positioning on one memorable quote.

And some buyers can't reconstruct their decision honestly — a committee decision, or a choice made by a predecessor. Interview several members of the buying group, and treat any single account's story as one data point.
""".trim(),
    ),

    Lesson("pos1", "Positioning is context", 9, """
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
            QA("A client's positioning workshop opens with 'what makes us great?' The team lists eleven strengths. What do you change about the order, and why?", "Start with competitive alternatives — what customers would do if you didn't exist. Strengths only matter relative to those; then unique attributes → the value they enable → who cares most → the category that makes the value obvious."),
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
        withAi = """
Positioning matters more when AI assistants describe and compare companies for buyers: your category, best-fit customers and differentiators must be stated so clearly and consistently that a machine repeats them correctly. Use agents to check how assistants describe your client today and to test positioning options against customer language — but the choice of where to compete is still a human judgment about where you can win.
""".trim(),
        deeper = """
Running the positioning process with a leadership team.

Before the session: gather evidence — win/loss notes, switch-interview summaries, the CRM's top and bottom customers, sales call recordings, and how competitors describe themselves. Without evidence, the session becomes a debate about opinions.

In the session (half a day, CEO plus sales, product, marketing and success leaders), work through Dunford's components in order:
1. Competitive alternatives: what would customers do if you didn't exist? Include spreadsheets, hiring, doing nothing.
2. Unique attributes: capabilities the alternatives lack — features, expertise, business model, delivery. Be strict: 'great support' isn't unique unless proven.
3. Value: for each attribute, the benefit it enables, then the evidence (numbers, customer quotes). Group into two or three value themes.
4. Best-fit customers: who cares most about that value? Describe them by characteristics that make them care, not just size and industry.
5. Market category: the frame that makes the value obvious to those customers. Test several options; choose the one where you can win.
Then add relevant trends only if they make the value more urgent.

After the session: write the positioning canvas (one page), test it with five to ten best-fit customers and the sales team, then translate it into messaging, the sales pitch, the website and targeting. Positioning is the input to everything else, not a tagline.

When to revisit: a new product line, a shift in the market (a new competitor, a technology change), a move up- or down-market, or win rates falling against a specific alternative. Otherwise, hold steady — repositioning every year confuses the market and the team.

Common mistakes: starting with the category instead of alternatives; listing features as 'value'; choosing a best-fit segment because it's big rather than because it cares; and writing the result as an internal document nobody uses in sales.
""".trim(),
        breaks = """
If the company already leads a category buyers understand, head-to-head positioning is often right — narrowing to a subsegment would give away ground it already owns. Big fish, small pond is the default for challengers, not leaders.

Positioning work needs real customer evidence. Running Dunford's five components in a workshop without interviews or win/loss data produces the leadership team's beliefs, neatly formatted. If you have no evidence yet, the first output is a hypothesis to test, not a new homepage.

And positioning can't fix a product with no unique attributes. If the honest answer to 'what can we do that alternatives can't?' is 'nothing', the problem belongs to product strategy, and the marketing job is to say so.
""".trim(),
    ),

    Lesson("pos2", "An ICP that actually filters", 7, """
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
            QA("The CRM has 300 customers. The CEO says 'our ICP is anyone with 10+ staff'. How do you test that?", "Rank customers by retention, expansion, sales-cycle speed and margin; compare the top and bottom fifth on size, segment, situation and trigger. If 10+ staff appears in both, it isn't the ICP — the difference between the two groups is."),
            QA("Sales resists writing an anti-ICP. What's the business case?", "It frees sales time from deals that rarely close or quickly churn, and makes forecasts honest."),
            QA("Sales pushes back: 'If we stop selling to small clinics, we'll miss our number this quarter.' How do you handle the anti-ICP?", "Phase it: route small clinics to self-serve or a lighter motion now, show the win-rate and churn data, and agree a quarter-by-quarter shift — don't switch off revenue overnight."),
        ),
        example = """
ShiftWell top 20% of customers: 8–25 practitioners, physiotherapy or multi-discipline, an office manager who owns scheduling, previously on shared calendars. Net revenue retention 140% in year two (top-quintile customers only).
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
        withAi = """
Ask an agent to enrich your best and worst 50 customers (size, specialty, software used, hiring, number of sites) and test which attributes actually separate them. It finds firmographic patterns fast. It can't see the situation — 'opened a second room', 'office manager just left' — which only interviews and call notes reveal, and which is usually what makes the ICP sharp. Use the enrichment to target; use the interviews to define.
""".trim(),
        deeper = """
Building an ICP from data, step by step.

1. Export customers with: revenue, retention status, expansion, time to close, sales cycle, gross margin (if service-heavy), support load, and firmographics (size, industry, region, tech stack). Add the trigger and source where known.
2. Rank customers by value — a simple score combining retention, expansion and margin works. Split into top 20%, middle and bottom 20%.
3. Compare top and bottom on every attribute. Look for what the top group shares that the bottom lacks: a size range, a type of operation, a tool they use, a situation they were in when they bought.
4. Add interviews with a few top customers to understand why those traits matter — the mechanism behind the pattern.
5. Write the ICP in three layers: firmographics (who), situation and trigger (when), pain (why). Add the anti-ICP: traits that predict churn, discounts or long cycles.

Making it operational. An ICP only matters if it changes behaviour:
- Targeting: ad audiences, outbound lists and ABM tiers built from it.
- Qualification: discovery questions and scoring rules (RevOps track) that check fit.
- Routing: poor-fit leads to self-serve or nurture, not sales.
- Messaging: speak to the situation and pain, not generic benefits.
- Reporting: track the share of pipeline and wins that fit the ICP; it should rise.

The ICP for buying committees. In B2B, also define the people: economic buyer, champion, users and blockers, with their concerns. A perfect-fit company with the wrong contact still stalls.

Common mistakes: an ICP so broad it excludes nobody; an ICP based on who the founder likes to sell to rather than who succeeds; ignoring the anti-ICP because sales fears lost revenue; and never updating it as the product and market change (review twice a year).
""".trim(),
        breaks = """
An ICP built only from current customers inherits the company's past strategy. If the business is deliberately moving upmarket or into a new segment, the best future customers may look nothing like today's top 20%. Use data for the core, and a reasoned hypothesis for the new segment.

With fewer than about 30 customers, 'top 20% vs bottom 20%' compares a handful of accounts — anecdotes, not patterns. Combine the data with interviews and be ready to revise quickly.

And an anti-ICP is a targeting decision, not a rule against ever selling to them. If a poor-fit customer arrives inbound and can be served cheaply (self-serve, partner), take the revenue — just don't spend sales time and marketing money chasing them.
""".trim(),
    ),

    Lesson("pos5", "From positioning to messaging", 8, """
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
            QA("The homepage lists twelve features and converts at 0.8%. The CEO wants to add a thirteenth. What do you propose instead?", "A messaging hierarchy: one value proposition in the customer's words, three pillars tied to unique attributes, proof under each, and the top objections answered. Features move below as evidence."),
            QA("The founder writes a positioning statement that would fit any of three competitors. What do you change first?", "The 'unlike [alternative], we [differentiator]' part — it must name the real alternative customers consider and an attribute only this company has. If that line is generic, everything above it is too."),
            QA("You've rewritten the homepage. What's the cheapest test before launch?", "Show it to five customers and ask them to say what the company does — if answers vary, the message isn't landing."),
            QA("Two homepage headlines: A won the ad test on click-through by 40%; B produced more demos per visitor on the page. Which ships?", "B. Ads test attention, not understanding or buying. Judge messaging on downstream conversion — demos and qualified pipeline — not clicks."),
            QA("A 'book a demo, 20% off' campaign aimed at a cold audience of clinic managers flops. What's the likely awareness mismatch, and what would you run instead?", "The offer speaks to buyers who already know the product; a cold audience is mostly unaware of the solution or only aware of the problem. Lead with the problem and its cost (double bookings, idle rooms), offer a free resource, and keep the demo ask for people who've engaged."),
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
        withAi = """
A good messaging hierarchy is now a prompt: paste it into every content, ad and outbound agent as the brief, with proof points marked 'use only these numbers'. Then run a weekly check — an agent compares live pages, ads and sales emails against the hierarchy and flags drift. The failure to watch for is invented proof: models fill gaps with plausible statistics and customer names.
""".trim(),
        deeper = """
Building a messaging hierarchy that the whole company uses.

The value proposition: one sentence that says who it's for, the outcome, and how it's different. Write ten versions; test the best three with customers. It should sound like something a customer would say, not a slogan.

The three pillars: the main reasons best-fit customers choose you, each tied to a unique attribute and value from the positioning. Each pillar needs a short headline, two or three lines of explanation, and proof (a number, a customer quote, a third-party validation).

Objection handling: the five most common objections from sales calls, with the best answers, proof and the question to ask back. These belong in the hierarchy because they shape the website, the pitch and the FAQ.

Writing rules that make messaging work:
- Use the customers' words from interviews; they convert better than internal language.
- Specific beats clever: 'no more double-booked rooms' beats 'scheduling, reimagined'.
- Lead with the outcome, then explain the mechanism.
- Every claim has proof nearby.
- Cut anything a competitor could say equally truthfully.

Rolling it out. Messaging fails when it lives in a document. Rebuild the homepage, the sales deck and the main ad angles from it in the same month; train sales on it (Product marketing & GTM track); create a one-page cheat sheet for everyone who talks to customers, including support and the founder.

Measuring it. Watch homepage-to-demo conversion, ad performance by angle, and — most telling — whether prospects repeat your language back on calls. Sales call recordings are the best test: if reps and buyers use the words, it's working.

Common mistakes: messaging written by committee (every stakeholder's favourite feature included); pillars that are features rather than reasons to buy; and no proof, which turns messaging into claims.

Match the message to how aware the buyer is. Eugene Schwartz's Breakthrough Advertising describes five levels of awareness: unaware (doesn't know they have the problem), problem-aware (feels the pain, doesn't know solutions exist), solution-aware (knows solutions exist, doesn't know you), product-aware (knows you, isn't convinced), and most aware (ready, waiting for the right offer or moment). Each needs a different message. A discount or 'book a demo' speaks only to the most aware; a comparison page speaks to the product-aware; a story about the cost of double bookings speaks to the problem-aware. Most of any market sits in the first two levels, which is where messages have to work hardest and cost most — and where the biggest pool of future buyers is. When a campaign underperforms, check whether the message assumes more awareness than the audience has.
""".trim(),
        breaks = """
Messaging hierarchies can produce copy that's technically correct and emotionally dead. The hierarchy is the internal skeleton; the words on the page still need a writer who can make a tired office manager feel understood.

Testing headlines as ads tests clicks, not understanding or buying. A clickbait-ish headline can win the ad test and lose on the page. Look at downstream conversion, not just click-through.

And in some categories, the buyer and the user hear different messages: the CFO wants cost and risk, the user wants an easier day. One hierarchy can hold both, but the homepage may need a path for each rather than one line for everyone.
""".trim(),
    ),

    Lesson("pos6", "Pricing and packaging are marketing", 8, """
Pricing is the most powerful growth lever most companies barely touch. A small price improvement drops straight to profit, and packaging shapes who buys and how they grow.

Principles worth knowing:
- Value metric: charge on the unit that grows with customer value (per practitioner, per transaction, per seat) so revenue expands as customers succeed.
- Good-better-best: three tiers, each for a distinct segment. The middle should be the obvious choice; the top anchors it.
- Fences: features that separate tiers by segment need (integrations, permissions, support) rather than crippling the product.
- Willingness to pay: ask customers in research ("At what price would this be too expensive to consider? So cheap you'd doubt the quality?") — Van Westendorp's price sensitivity questions — or test with real offers.

Madhavan Ramanujam's Monetizing Innovation argues for designing the product around the price: understand willingness to pay before building, not after.

As a fractional CMO you often won't own pricing, but you should raise it. When positioning moves upmarket, pricing usually lags behind — and the mismatch quietly kills conversion or margin.

Pricing in the agent era. Two shifts matter in 2026. First, when AI agents do work that people used to do, seat counts shrink while the value delivered grows — a per-seat price can fall exactly as the customer gets more from the product. Check whether your client's value metric follows users or outcomes, and look at hybrid models (a platform fee plus usage, credits or outcomes). Second, AI features carry real running costs: inference can pull software gross margins from the 80s toward 50–65%. That lowers contribution per customer and therefore the CAC the business can afford — model it before setting acquisition targets.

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
            QA("You survey 40 customers with Van Westendorp's questions and the 'too cheap' point is above your current price. What do you do with that?", "Treat it as a strong signal you're underpriced, not a new price. Test a higher price on new customers (or a new top tier), watch win rate and discounting, and grandfather existing customers."),
            QA("A client wants to cut prices 20% to win more deals. What do you check first?", "Win/loss reasons and discounting: are deals lost on price, or on value and fit? Cutting list price rarely fixes a value or targeting problem and drops straight off margin."),
        ),
        example = """
ShiftWell before: one plan, $450/month flat, whatever the clinic's size.
After: per-practitioner pricing — Essentials $29/practitioner (scheduling, self-serve only, no sales time), Clinic $45 (rooms + insurance-aware booking, most popular), Group $65 (multi-location, permissions, priority support).
Effect across the range: a 14-practitioner clinic on Clinic pays $630 (+40%); a 25-practitioner one $1,125; a 7-practitioner clinic pays $315, less than before — a deliberate trade for a better-fitting tier. Small clinics land on self-serve Essentials, served without sales cost (see the self-serve lesson). Average revenue per new clinic rose from about $450 to $630, and revenue now expands automatically as clinics hire.

Elsewhere — Northline (DTC): instead of discounting, good-better-best within a product line — the Trail shell ($180), the Ridge shell ($260, most popular), the Summit shell ($390, anchor). Bundles (shell + midlayer) lifted AOV from $96 to $121, which moved first-order contribution above zero after ad cost.
""".trim(),
        exercise = Exercise(
            "For a company in your niche, propose a value metric and three tiers (names, prices, who each is for, the fences), and how you'd test it.",
            listOf("Value metric grows with customer value", "Tiers map to segments", "Sensible fences", "Careful test plan"),
        ),
        sources = listOf("Madhavan Ramanujam & Georg Tacke — Monetizing Innovation", "Patrick Campbell / ProfitWell — pricing research"),
        withAi = """
AI can analyse win/loss data, discount patterns and usage to suggest value metrics and price points, and buyers' AI agents increasingly compare prices across vendors automatically. Expect less tolerance for hidden or inconsistent pricing. The pricing decision itself — trading off growth, margin, positioning and customer trust — remains a leadership call.
""".trim(),
        deeper = """
Running a pricing project, step by step.

1. Understand value: from interviews and data, what outcomes do customers get and how do they measure them? Which segments get the most value?
2. Choose the value metric: the unit that grows with value (practitioners, locations, transactions, seats, usage). Test it against three criteria — customers understand it, it grows as they get more value, and it's hard to game.
3. Design packaging: tiers by segment and need, not by random feature lists. Typical pattern: an entry tier for smaller customers, a core tier most should buy, and a premium tier with features that only advanced customers need (plus services like premium support or implementation).
4. Research willingness to pay: Van Westendorp questions in interviews or a short survey; analyse past win/loss by price; look at discounting data. For bigger decisions, conjoint analysis with a research partner.
5. Set prices: anchor on value and alternatives; check margins and CAC economics; make the middle tier the obvious choice.
6. Roll out: new customers first; existing customers with notice, a clear reason and often a grace period; enable sales to explain it.
7. Measure: win rate, average deal size, discount rate, tier mix, churn and expansion by cohort.

Price increases for existing customers. Communicate early (60–90 days), tie the increase to value delivered (new features, results), offer an annual prepay option at the old price, and protect at-risk accounts individually. Watch churn by cohort for two quarters.

Discounting policy is part of pricing. List price matters less than what customers actually pay. Set approval bands and require a trade for every concession (PE track's pricing lesson goes deeper).

Common mistakes: copying competitors' prices; too many tiers; a value metric that punishes usage customers want; raising prices without improving the value story; and letting sales discount freely, which makes the price list fiction.
""".trim(),
        breaks = """
Value-based pricing assumes buyers can perceive the value. In immature categories, or where the outcome is hard to measure, buyers anchor on competitors' prices or on cost. Do the education and proof work first, or price close to the visible alternatives.

Three tiers aren't sacred. Some products are better with one simple price (clarity wins), or with usage-based pricing and no tiers. Choose the structure that matches how customers get value, not a template.

And changing prices for existing customers is a retention decision as much as a pricing one. A well-designed new price list can still cause churn if it's communicated badly. Grandfather, give notice, and tie any increase to delivered value.
""".trim(),
    ),

    Lesson("pos7", "Competing without a feature war", 7, """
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
            QA("Sales wants a 20-page battlecard against the main rival. What do you give them instead?", "One page: when we win and lose against them (from win/loss data), their top three claims with our answers, two landmine questions to ask early, and proof. Updated monthly. Long cards don't get used on calls."),
            QA("You have \$10k for competitive research: an analyst report, a feature-comparison spreadsheet, or win/loss interviews. Which, and why?", "Win/loss interviews with recent buyers. They tell you why deals are really won and lost — often price, risk or the status quo — which no feature grid or report shows."),
            QA("Win/loss shows 60% of lost deals go to 'no decision'. Where should competitive effort go?", "Into no-decision, not battlecards — but split it first. Buyers who prefer the status quo need a sharper case for change (cost of inaction). Buyers who agree they should change but fear getting it wrong need the opposite: a clear recommendation, fewer options, a smaller first step and risk taken off the table (JOLT). Pushing urgency on a fearful buyer makes it worse."),
        ),
        example = """
Battlecard — ShiftWell vs BigScheduler.
We win: clinics with shared rooms and 5–30 practitioners.
We lose: single-practitioner practices (they're cheaper) and hospital groups (they integrate with the EHR).
Their claim: "All-in-one platform." Our answer: "For clinics with shared rooms, the scheduling engine is the product — ask them how they prevent room double bookings."
Landmine: "Can you show me how two practitioners sharing one room are scheduled?"

Elsewhere — Northline (DTC): the real competitor wasn't another brand, it was 'keep wearing the old jacket'. Battlecard equivalent: content on when a shell actually needs replacing, a repair service that earned trust, and a trade-in credit. Trade-in customers repeat at 38% within a year — well above the 31% average.
""".trim(),
        exercise = Exercise(
            "Write a battlecard for a company in your niche against its main competitor: when we win, when we lose, their main claim and our answer, one landmine question.",
            listOf("Honest win/lose conditions", "Sharp answer to their claim", "Effective landmine", "Fair, not trash talk"),
        ),
        sources = listOf("April Dunford — Obviously Awesome", "Matthew Dixon & Ted McKenna — The JOLT Effect (indecision vs status quo)"),
        withAi = """
Competitive monitoring is now a natural agent job: websites, pricing pages, release notes, job posts and reviews summarised weekly. Use it to keep battlecards current. Win/loss interviews still need a human — buyers tell people things they'd never type into a survey.
""".trim(),
        deeper = """
Building a competitive intelligence system, not a one-off slide.

Sources, in order of value:
1. Win/loss interviews (monthly, five or so), run by someone other than the seller.
2. Sales call recordings — search for competitor names and listen to how buyers describe them.
3. Closed-lost reasons in the CRM, with the competitor named.
4. Customer and churned-customer interviews.
5. Public signals: competitors' websites, pricing pages, job posts, reviews, release notes and their customers' reviews.

From intelligence to tools:
- Battlecards for the top two or three competitors and for the status quo: when we win, when we lose, their claims and our answers, landmine questions, proof, and how to position against them in one line.
- A comparison page per major competitor — honest, factual, dated.
- Objection answers in the messaging hierarchy.
- Positioning updates when patterns shift.

Landmine questions are the most useful sales tool. They're questions that lead the buyer to discover a weakness in the alternative themselves: 'How does your current tool handle two practitioners sharing a room when one runs late?' They work because the buyer reaches the conclusion, not the seller.

Competing with 'no decision'. For many B2B companies, no decision wins more deals than any competitor, and it has two different causes. Status-quo preference — the buyer isn't convinced change is worth it — calls for a stronger case: quantify the cost of inaction in their numbers. Indecision — the buyer wants to change but fears making the wrong choice — is the bigger share in Dixon and McKenna's research, and urgency or fear tactics backfire on it. It calls for JOLT (Selling & closing track): judge how indecisive they are, offer a clear recommendation, limit the options and research, and take risk off the table with a smaller first step, guarantees or migration support.

Keeping it current: a monthly 30-minute competitive review with sales and product; battlecards dated and updated quarterly; one owner (usually product marketing, often you).

Common mistakes: battlecards that are feature checklists; trashing competitors in front of buyers; ignoring indirect alternatives; and intelligence that never reaches sales in a usable form.
""".trim(),
        breaks = """
Sometimes a feature gap really is losing deals — a missing integration that's a hard requirement. Telling sales to 'reframe' won't help; the honest move is to bring the evidence to product and, meanwhile, disqualify those deals early.

Neutral win/loss interviews can be expensive for small companies. Doing them yourself is fine, as long as you're not the person who sold the deal, and you ask about the decision, not the salesperson.

And 'never trash competitors' doesn't mean never compare. In categories where buyers actively compare, an honest comparison page that admits where the competitor is better often wins more trust — and more of the deals you should win.
""".trim(),
    ),

    Lesson("pos3", "Strategy is choosing", 8, """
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
            QA("A plan says 'grow 40%' and lists twelve initiatives with owners. The CEO thinks it's a strategy. What's missing?", "A diagnosis of the real obstacle and a guiding policy for dealing with it; then three or four coherent actions instead of twelve. Twelve initiatives with no diagnosis is a to-do list."),
            QA("A strategy deck promises to 'leverage synergies to become the category leader' and sets ambitious targets, but never names what's in the way. What do you tell the CEO?", "That it's fluff plus goals: it doesn't face the challenge. Ask 'what's stopping us from growing faster right now?' and build the strategy from the answer."),
            QA("Your one-page strategy has a sharp diagnosis and a clear stop list, but the board loves it and nothing changes in budgets or hiring. What's wrong?", "No coherent actions: a strategy is real only when money, people and time move. Tie each bet to a budget line, an owner and a date — and cut the stopped work from the budget."),
            QA("The CEO's 'strategy' is: grow 50%, launch in two markets, and improve the brand. What do you ask?", "What's the main challenge, what's our approach to it, and what will we stop doing to fund it? Those are goals; until the three questions have answers there's no strategy to execute."),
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
        withAi = """
An AI can write a plausible strategy document in seconds; that's exactly why a strategy built on a real diagnosis is worth more. Use agents to gather evidence and to argue against your draft ('what would a sceptical board member say?'). The kernel — the diagnosis, the guiding policy and the stop list — is your judgment and the leadership team's commitment, which no document generator provides.
""".trim(),
        deeper = """
Writing the one-page strategy with a client.

Start with the diagnosis, and spend most of the time there. Rumelt's point is that a good diagnosis simplifies an overwhelming situation by identifying the critical challenge. Ask: what's the one thing that, if solved, would make many other problems easier? Test candidate diagnoses against the evidence from the diagnostic. A strong diagnosis is specific enough that someone could disagree with it.

The guiding policy is the overall approach to the challenge — a direction that rules out options. 'Win multi-practitioner clinics by owning the double-booking problem, funded by stopping small-clinic acquisition' is a guiding policy. 'Grow faster through marketing excellence' is not.

Coherent actions: three to five bets that reinforce each other and follow from the policy. Each needs an owner, a timeline, a budget, a leading indicator and a checkpoint. Then the stop list: what the company will no longer do, with the money and time it frees.

Testing the strategy before committing:
- Does it face the real challenge, or avoid it?
- Would a smart competitor find it obvious? (If so, it may not create advantage.)
- Do the actions reinforce each other, or compete for the same resources?
- What would have to be true for it to work, and how will we know early if it isn't?
- Can the CEO explain it in two minutes?

Using the strategy. Put it at the top of every monthly review; check each new request against it ('does this serve the guiding policy?'); revisit the diagnosis quarterly. A strategy that isn't used to say no is decoration.

Common mistakes: confusing ambition with strategy ('be the leader in…'); too many bets; a diagnosis that's really a list of symptoms; and writing the strategy alone instead of with the leadership team, which leaves you owning a plan nobody else believes in.
""".trim(),
        breaks = """
In genuinely uncertain situations — a new market, a new category — a confident one-page strategy can be false precision. Use the kernel, but frame the bets as experiments with explicit learning goals and decision dates.

A strategy the leadership team didn't help build is easy to sign and easy to ignore. The one page is the output; the debate that produced it is what makes people follow it. Build it with the CEO and key leaders, not for them.

And 'say what you stop' can be politically impossible in week three. Sometimes you name the stop list now and phase it, starting with what nobody will defend.
""".trim(),
    ),
))
