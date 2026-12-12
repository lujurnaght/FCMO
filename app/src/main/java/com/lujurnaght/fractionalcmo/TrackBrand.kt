package com.lujurnaght.fractionalcmo

/** Track: Brand & creative. How brands actually grow, and how a CMO judges the work. */
val BRAND = Track("brand", "Brand & creative", "How brands grow, distinctive assets, entry points, the budget split, judging creative, measuring brand.", listOf(

    Lesson("br1", "How brands actually grow", 8, """
Most founders think of brand as a logo and a tone of voice. The evidence says brand is something much more commercial: the likelihood that your company comes to mind, and is easy to buy, when a buyer enters the market. That likelihood is what turns marketing spend into growth years later.

The most cited body of evidence comes from the Ehrenberg-Bass Institute, popularised in Byron Sharp's How Brands Grow. Its central findings:

- Brands grow mainly by increasing penetration — winning more buyers — not by making existing buyers more loyal. Loyalty varies far less between brands than marketers assume.
- Double jeopardy: smaller brands have fewer buyers, and those buyers are also slightly less loyal. Small brands aren't small because of a loyalty problem; they're small because too few people think of them.
- Light and occasional buyers matter. A large share of any brand's sales comes from people who buy it rarely and barely think about it.
- Two assets drive growth: mental availability (being thought of in buying situations) and physical availability (being easy to find and buy).

Les Binet and Peter Field's B2B analysis of the IPA effectiveness database, done for LinkedIn's B2B Institute, found the same pattern in B2B: acquisition strategies beat loyalty strategies, and brands that keep a strong presence in buyers' minds grow faster. Add the 95:5 rule from the Channels track — most buyers are out of market at any moment — and the job becomes clear: you are building memory today among the people who will buy in one, two or three years.

Why a fractional CMO at a $5M company should care:
- Shortlists form before anyone fills in a form. B2B buyers usually start a search with a few vendors already in mind, and most purchases go to a vendor on that first list. If you're not on it, your demand-capture spend is fighting for the leftovers.
- Brand shows up in sales metrics, not just surveys: higher win rates against known competitors, shorter cycles, smaller discounts, and cheaper paid search (people search for your name instead of the category).
- Capture channels saturate. When a client has harvested the in-market demand, more paid search buys the same buyers at higher prices. Brand is what grows the pool.

What this changes in practice:
- Reach beats depth. Reaching many category buyers lightly and often usually beats intense campaigns aimed at a small engaged group. In B2B, that means the whole buying committee across the whole ICP, not just the accounts already talking to sales.
- Consistency beats novelty. Memory is built by repetition of the same cues over years. Constant rebrands and campaign-of-the-quarter creative reset the clock.
- Physical availability counts in B2B too: listed on the marketplaces and review sites buyers use, integrated with the tools they already own, easy to trial, easy to procure (security docs, standard contracts, transparent pricing).

The CMO's role is to make the case for brand in the language of the business: pipeline, win rate, price, and the cost of capture rising — not "awareness".
""".trim(),
        listOf(
            "Ask every client: who is on the buyer's day-one shortlist, and are we?",
            "Plan for reach across the whole ICP and buying committee, not just engaged accounts.",
            "Audit physical availability: marketplaces, review sites, integrations, procurement friction.",
        ),
        listOf(
            QA("A client says their brand is small because customers aren't loyal enough. What does double jeopardy say?", "Small brands have fewer buyers who are also slightly less loyal. The fix is more buyers (penetration and mental availability), not a loyalty programme."),
            QA("Paid search CPCs keep rising and volume is flat, though the product is good. What's the brand explanation?", "In-market demand is harvested; capture channels saturate. Growth needs more buyers to know the brand before they enter the market."),
            QA("Mental vs physical availability in B2B — one example of each?", "Mental: being thought of when the board asks why pipeline is flat. Physical: listed on the marketplace, integrated with their stack, easy to procure and trial."),
            QA("Where does brand strength show up in a B2B company's own data?", "Win rate vs known competitors, sales-cycle length, discount levels, branded search, self-reported 'heard of you before' on deals."),
            QA("The CEO wants to shift budget from acquisition to a loyalty programme 'because keeping customers is cheaper'. What does the evidence say?", "Binet and Field found acquisition-led strategies markedly more effective than loyalty-led ones, in B2B too — growth comes mostly from more buyers. Fix retention through fit and product, but keep reaching new buyers."),
        ),
        example = """
ShiftWell, month two. Sales data: when a prospect says they'd heard of ShiftWell before the first call, win rate is 31%; when they hadn't, 11%. Average discount: 9% vs 19%.

Only 22% of deals are in the "heard of us" group. Moving that share to 40% at the same win rates would lift blended win rate from about 15% to about 19% with no extra leads — roughly a quarter more pipeline. Treat that as an upper bound: "heard of us" prospects skew toward referrals, partner deals and better-fit clinics, so compare win rates within the same source and segment before you promise it.

That's the brand case, made in the CEO's numbers: not "we need awareness", but "known buyers close three times as often and at half the discount, and we can measure whether we're growing the known pool."
""".trim(),
        exercise = Exercise(
            "For a company in your niche, make the commercial case for brand to a sceptical CEO in under 200 words. Use at least two business metrics where brand would show up (win rate, cycle, discount, CPC, shortlist), and say how you'd measure progress in 6 months.",
            listOf("Commercial language, not awareness talk", "Grounded in the evidence (penetration, mental/physical availability)", "Specific metrics and a measurement plan", "Persuasive to a numbers-first CEO"),
        ),
        sources = listOf("Byron Sharp — How Brands Grow", "Jenni Romaniuk & Byron Sharp — How Brands Grow Part 2", "Les Binet & Peter Field — The 5 Principles of Growth in B2B Marketing (LinkedIn B2B Institute)"),
        withAi = """
When AI assistants and agents shortlist vendors, mental and physical availability take new forms: being the brand an assistant names, and being easy for an agent to evaluate and buy. Brand still shapes the human brief ('find me something like X'), so memory in buyers' heads matters as much as ever — and is harder to fake with generated content.
""".trim(),
        breaks = """
Sharp's laws describe big categories with many buyers. If your client sells to 400 possible accounts, "reach all category buyers lightly" turns into "reach every person in those 400 accounts repeatedly" — which is account-based marketing, not mass advertising. The principle survives; the media plan changes completely.

In subscription businesses, expansion and retention are not "loyalty marketing" in Sharp's sense — net revenue retention is a huge growth driver and deserves its own investment. Don't use "penetration beats loyalty" to justify neglecting customers you already have.

Double jeopardy describes; it doesn't prescribe. A brand that serves a sharply defined niche can sit above the line (more loyal than its size predicts). That's often exactly where a fractional's client should be.

And brand can't rescue a broken product, a bad price or a poor fit. If churned customers tell you the product failed them, more memory just accelerates the bad word of mouth.
""".trim(),
    ),

    Lesson("br2", "Distinctive brand assets", 7, """
Distinctive brand assets are the non-name cues that make people think of a brand: a colour, a logo shape, a character, a tagline, a sound, a typeface, a recurring visual device, even a way of speaking. Jenni Romaniuk's Building Distinctive Brand Assets is the standard work.

Why they matter: buyers don't read your ads; they glance. An asset is a shortcut that attaches the glance to your brand. Without it, even a memorable ad may be credited to the market leader — great creative that builds someone else's brand.

Romaniuk judges an asset on two measures, both among category buyers:
- Fame: what share of buyers link the asset to your brand?
- Uniqueness: of the people who link it to any brand, what share link it only to yours?

That gives four positions:
- High fame, high uniqueness — use it everywhere, protect it fiercely.
- Low fame, high uniqueness — invest: it's yours, it just needs repetition.
- High fame, low uniqueness — avoid relying on it; it's shared with competitors (every security company is blue with a shield).
- Low fame, low uniqueness — ignore or drop it.

How to test: show category buyers the asset with the brand name removed and ask which brand it brings to mind. For B2B, 100–200 people from the ICP through a panel or your client's list is enough to see clear differences. No budget? Even 20 short interviews will expose an asset everyone confuses with a competitor.

Building assets:
- Choose few. One or two strong assets beat eight weak ones.
- Choose things competitors can't easily copy and that suit every channel — a colour combination, a character, a shape, a sound in video.
- Use them early and prominently in every piece of work, consistently, for years. Fame comes from repetition, not from quality alone.
- Write rules (an asset guide) so agencies, freelancers and AI tools apply them correctly.

Rebrands are where companies destroy value. A new logo and palette throws away years of memory structure. Before any rebrand, measure what the current assets are worth; keep what's famous and unique, and evolve rather than replace.

For B2B, assets matter even more than most founders think. Categories look alike — blue, abstract, "AI-powered platform" — so the first company to own a distinctive look in its niche gets disproportionate recognition at events, in feeds, on review sites and in sales decks forwarded inside the buying committee.
""".trim(),
        listOf(
            "Test the client's assets for fame and uniqueness before touching the brand.",
            "Pick one or two assets to own and put them in every piece of work, early.",
            "Write an asset guide so agencies and AI tools apply them consistently.",
        ),
        listOf(
            QA("A founder wants a full rebrand because they're 'bored of the logo'. What do you check first?", "The fame and uniqueness of the current assets among buyers. Boredom is internal; buyers have seen it far less. Keep what's famous and unique."),
            QA("Your team rates the new tagline 'iconic'. How do you find out if it's a real asset?", "Measure it among category buyers: fame (what share link it to your brand) and uniqueness (what share link it only to you). Internal familiarity isn't fame."),
            QA("An asset scores high fame but low uniqueness. What do you do?", "Don't rely on it — it's shared with competitors. Invest in a unique asset instead."),
            QA("An award-winning ad tested well, but half of viewers credited it to the market leader. What went wrong?", "Weak branding: no distinctive assets early and prominent, so the memory went to someone else."),
            QA("You have no research budget. How do you test whether the zip pull, the colour and the tagline are real assets?", "Show each to ICP buyers with the name removed and ask which brand it brings to mind — 20 quick interviews for a first read, 100–200 responses if you need numbers to defend a decision."),
        ),
        example = """
Northline (DTC outdoor apparel, $8M). The team uses dark green, a mountain-line logo and the tagline "Built for the long way round".

Test with 150 outdoor-apparel buyers, brand name hidden:
- Dark green: only 6% link it to Northline (34% name a brand for it, and just 18% of them say Northline) — and the big outdoor brands own green. Low fame, low uniqueness: stop relying on it.
- Mountain-line logo: 9% name a brand; 80% of those say Northline. Low fame, high uniqueness: invest.
- Tagline: 6% recognise it; most guess wrong. Ignore for now.
- The orange zip pull on every jacket (nobody thought of it as an asset): 21% name a brand and 74% of those say Northline — 15% link it to Northline, the highest fame of any asset, and highly unique. Not famous yet, but the best candidate to build.

Decision: orange becomes the accent colour in every ad, the zip pull opens every video, the mountain line is used everywhere for two years. Green stays only as a background.
""".trim(),
        exercise = Exercise(
            "Take a company in your niche. List its current brand assets, place each in Romaniuk's four positions (with your reasoning or an informal test), and choose the one or two assets you'd build for the next two years, with the rules for using them.",
            listOf("Assets correctly identified, beyond the name", "Fame/uniqueness reasoning is sound", "Focused choice of one or two assets", "Practical usage rules"),
        ),
        template = "brandaudit",
        sources = listOf("Jenni Romaniuk — Building Distinctive Brand Assets", "Byron Sharp — How Brands Grow"),
        withAi = """
Generative AI makes it easy to produce on-brand-looking content at scale — and easy for every competitor's content to look the same. Distinctive assets are a defence: write them into the guidelines every agent uses, check outputs for correct use, and protect them from being diluted by off-brand generated material.
""".trim(),
        breaks = """
If the company is young and nobody knows any of its assets, there's nothing to protect — fame is near zero everywhere. Don't spend months testing; choose distinctive assets deliberately now and commit to them. The rule "never rebrand" applies to brands with memory structures worth keeping.

A rebrand is right when the existing brand carries a real negative (a scandal, a merger, a name tied to a product the company no longer sells) or when it actively blocks the new positioning — for example a consumer-looking brand moving upmarket into enterprise. Even then, carry over whatever is famous and unique.

Distinctiveness is not differentiation. Assets help people recognise you; they don't give anyone a reason to choose you. A company with a famous mascot and a weak value proposition is easy to recognise and easy to ignore. You need both: positioning for the reason, assets for the recognition.
""".trim(),
    ),

    Lesson("br3", "Category entry points", 7, """
Mental availability isn't "awareness". It's the probability of being thought of in the specific situations where buyers need the category. Jenni Romaniuk calls those situations category entry points (CEPs): the cues — needs, moments, contexts, feelings — that make a buyer start thinking about a category.

A brand known by many people but linked to only one situation has low mental availability. A brand linked to many CEPs, among many buyers, gets thought of more often — and gets bought more often.

Finding CEPs: think of the questions around a buying moment.
- Why: what need or problem triggered it? ("A practitioner quit over double bookings.")
- When: what moment? ("Board meeting in six weeks", "opening a second location", "end of the financial year.")
- Where and with whom: in what setting, with whom present? ("Office manager and owner, after a bad week.")
- With what: alongside which tools or events? ("Migrating practice-management software.")
- How they feel: what emotion? ("Embarrassed in front of patients.")

The best source is the research you already do: switch interviews (the push of the old way is usually a CEP), sales call notes, and the "why now?" answers in discovery. Collect them in the buyer's words.

Then prioritise. A useful CEP is common (many buyers experience it), not owned by a competitor, and something your brand can credibly claim. Map each CEP against those three and pick a handful to build.

How CEPs change the work:
- Content and ads are built around situations, not features. "Opening a second clinic? Here's how to schedule shared rooms across both" beats "Powerful multi-location scheduling".
- Search and AI assistants: buyers type and ask in CEP language ("how to stop double booking treatment rooms"). Pages and answers anchored on CEPs get found.
- Sales uses CEPs as triggers: the moments to reach out (see the Pipeline track's triggers — same idea, seen from the buyer's side).
- Measurement: survey ICP buyers with a list of CEPs and ask which brands come to mind for each. Your share of those links, against competitors, is your mental market share — a leading indicator of sales share.

For B2B, CEPs often sit with different people in the buying committee: the CFO's entry point ("cost per booking is out of control") differs from the office manager's ("I spend Monday mornings untangling the calendar"). Map them by role.
""".trim(),
        listOf(
            "Build a CEP list from interviews and sales calls, in buyers' words.",
            "Prioritise CEPs that are common, unowned and credible for the brand.",
            "Brief content, ads and pages on situations, not features.",
        ),
        listOf(
            QA("Awareness is high but sales are flat. What mental-availability problem might explain it?", "The brand is linked to too few buying situations (CEPs), so it isn't thought of when most buyers enter the market."),
            QA("You need to find category entry points for clinic software. What do you ask in interviews?", "The situation before they looked: why then, when, where, with whom, with what else, and how they felt — e.g. 'we opened a second room and the calendar broke'. Those situations are the CEPs."),
            QA("Interviews surface eight CEPs. You can build three. How do you pick?", "Common among buyers, not already owned by a competitor, and credible for this brand. A CEP only a few buyers meet, or one the leader owns, is a poor use of memory-building money."),
            QA("How do you measure mental market share?", "Survey category buyers on a list of CEPs, ask which brands come to mind for each, and compare your share of links with competitors'."),
            QA("Why map CEPs by role in B2B?", "Each member of the buying committee enters the category through different situations; messaging must reach each one."),
        ),
        example = """
ShiftWell CEPs collected from 9 switch interviews and 20 sales calls:
1. "A practitioner threatened to quit over double bookings." (Common, unowned, credible — build.)
2. "We're opening a second location." (Common, partly owned by a big competitor's multi-site message — build, with a sharper angle on shared rooms.)
3. "Our insurance claims keep getting rejected." (Credible but rare — support content only.)
4. "The board asked why front-desk costs grew." (CFO and owner entry point — build for the buying committee.)
5. "We're switching practice-management software." (Common, perfect timing — partner channel and integration pages.)

Plan: a page, an ad angle and a sales trigger for 1, 2, 4 and 5. Baseline survey of 180 clinic managers: ShiftWell linked to an average of 0.4 CEPs per buyer aware of it; the market leader 1.6. Target: 0.8 within 12 months.
""".trim(),
        exercise = Exercise(
            "List eight category entry points for a company in your niche (with the why/when/where/with whom/with what/feeling they come from and the buying-committee role), score each on common/unowned/credible, and choose the four you'd build, with one piece of content or ad angle for each.",
            listOf("CEPs are real buying situations, not features", "Sensible scoring", "Covers multiple buying roles", "Concrete content for each chosen CEP"),
        ),
        template = "brandaudit",
        sources = listOf("Jenni Romaniuk — Better Brand Health", "Jenni Romaniuk & Byron Sharp — How Brands Grow Part 2", "Bob Moesta — Demand-Side Sales 101 (the push behind a switch)"),
        withAi = """
Buyers increasingly describe their situation to an AI assistant ('we're opening a second clinic…'). That makes category entry points directly searchable: content and pages anchored on CEPs are what assistants find and cite. Use agents to mine calls, reviews and forums for CEP language at scale.
""".trim(),
        breaks = """
In a tiny market — a few hundred accounts — a quantitative CEP survey may be impossible or too expensive. Use the qualitative version: interviews and call notes coded by CEP, plus deal-level questions ("what made you start looking?"). The thinking is the same without the statistics.

Not every CEP is worth owning. A situation that's common but leads to low-value or poor-fit customers (the anti-ICP's favourite entry point) will grow volume and hurt economics. Filter CEPs through the ICP.

And CEPs aren't a substitute for a decision about positioning. A brand that tries to own every situation stands for nothing. Choose a few that reinforce the position, and go deep.
""".trim(),
    ),

    Lesson("br4", "The budget: brand, activation and share of voice", 8, """
Two pieces of evidence should shape every marketing budget you set.

1. The brand–activation balance. Les Binet and Peter Field, working on the IPA effectiveness database, found that brand building and sales activation work differently. Activation (offers, direct response, lead generation) produces sales spikes that fade quickly. Brand building produces smaller immediate effects that accumulate over years and make all activation cheaper. The most effective balance in consumer markets averaged around 60% brand, 40% activation. In their B2B analysis for LinkedIn's B2B Institute, the most effective balance was about 46% brand and 54% activation — close to half and half.

Most B2B companies spend far less than that on brand — often under 10% — because activation shows up in the dashboard and brand doesn't.

2. The share-of-voice rule. Share of voice (SOV) is your share of total advertising spend in the category; share of market (SOM) is your share of category sales. Brands whose SOV is above their SOM tend to grow; below it, they tend to shrink. The difference is excess share of voice (ESOV). In the B2B Institute analysis, roughly every 10 points of ESOV was associated with about 0.7 points of extra market share growth per year (in consumer markets the figure is closer to 0.5).

How to use these without fooling yourself:
- Estimate SOV with proxies. Exact category spend is rarely known. Use ad libraries (Meta, LinkedIn, Google's transparency centre), paid search tools, sponsorship and event presence, and estimates from agencies. Directional is enough.
- Share of search (your brand's share of branded searches in the category, an idea popularised by Les Binet) tracks share of market and moves before it. For B2B, volumes are small and noisy, so look at quarters, not weeks.
- Define the category you compete in. A small company can't outspend a giant across a whole market, but it can have high SOV in a sharply defined segment. This is where positioning and budget meet.
- Brand building needs time and consistency. Expect effects over 6–24 months. Cutting brand when results lag is the most common way companies waste what they've already spent.

What "brand" spend means in B2B: work aimed at the whole category, out of market as well as in, built to be remembered — video, audio, out-of-home in clustered locations, sponsorships, founder-led content at scale, events, distinctive creative on LinkedIn and wherever the ICP spends attention. "Activation" is aimed at people ready to act now: search, retargeting, demo offers, outbound.

The CMO's job is to set the split deliberately for the company's stage, runway and category, and to explain to the CEO and board why some of the budget will not show up in last-click attribution — before the first quarterly review, not after.
""".trim(),
        listOf(
            "Estimate the client's SOV against SOM in the category they actually compete in.",
            "Set the brand/activation split deliberately; explain it to the board in advance.",
            "Track share of search quarterly as an early signal of share of market.",
        ),
        listOf(
            QA("A B2B client spends 90% of its budget on activation and asks if that's fine. What do you tell them?", "In B2B, Binet and Field's evidence points to roughly half brand, half activation (about 46/54). At 90% activation they're harvesting demand without replenishing it — expect rising capture costs. Shift gradually and track branded search and 'heard of us'."),
            QA("A client has 4% share of voice and 9% market share. What do you expect if nothing changes?", "Slow decline: SOV below SOM tends to shrink share over time."),
            QA("The CEO asks what an extra 10 points of share of voice would buy. What's your honest answer?", "On B2B averages, about 0.7 points of market share a year (≈0.5 in consumer) — an average across many brands, not a promise. Show the range, the time lag, and the leading indicators you'll watch."),
            QA("A small company can't outspend the leader. How can it still get positive ESOV?", "Define a narrower segment and concentrate spend there, where its SOV can exceed its SOM."),
            QA("The CEO wants to cut brand spend after one quarter without results. What's your answer?", "Brand effects build over 6–24 months; cutting now wastes what's already spent. Show leading indicators (share of search, branded search, 'heard of us' on deals) instead."),
        ),
        example = """
ShiftWell sells into a segment — multi-practitioner clinics — worth about $35M a year in software revenue. ShiftWell's revenue from that segment (excluding small clinics) is about $2.6M: roughly 7% share of market.

All advertising in the segment is estimated at $1.35M a year, of which about $500k is reach and brand activity (video, LinkedIn awareness, conference sponsorships) and the rest search. ShiftWell spends $216k — all of it on Google search, none on reach. ESOV evidence is about voice that builds memory, so count reach spend: ShiftWell's share of voice there is about 0% against a 7% market share. ESOV ≈ −7 points.

Expectation from the B2B average: negative ESOV predicts slow share loss — roughly 0.5 points a year ≈ $175k of ARR — as competitors build memory and ShiftWell harvests it. Moving $75k into reach would take its brand SOV to about 15% (ESOV ≈ +8): the same arithmetic then predicts share gain instead of loss.

Plan: keep total spend flat; move about 35% ($75k) into brand — a recurring video series on running multi-practitioner clinics, distinctive LinkedIn creative to clinic owners and office managers, and two industry-conference sponsorships — while trimming the weakest search terms. Leading indicators: share of search vs the two main competitors, branded search volume, "heard of us before the call" on deals. Review at 6 and 12 months.
""".trim(),
        exercise = Exercise(
            "For a company in your niche, estimate its share of market and share of voice in the segment it competes in (show your proxies), propose a brand/activation split with reasons tied to stage and runway, and write the two sentences you'd say to the board about why part of the budget won't show in attribution.",
            listOf("Sensible SOV/SOM estimates with stated proxies", "Split fits stage, runway and category", "Correct use of the ESOV rule", "Board-ready explanation"),
        ),
        template = "plan90",
        sources = listOf("Les Binet & Peter Field — The Long and the Short of It (IPA)", "Les Binet & Peter Field — The 5 Principles of Growth in B2B Marketing (LinkedIn B2B Institute)", "Peter Field — Effectiveness in Context (IPA)"),
        withAi = """
Share of voice now has a new, unpriced component: how often assistants name the brand for category questions. You can't buy most of it, but brand spend shapes it through the memory and third-party mentions assistants draw on. Track it next to share of search, and remember that ChatGPT and AI Mode ads are activation, not brand.
""".trim(),
        checked = "2026-12-12",
        breaks = """
The splits and the ESOV rule are averages from IPA effectiveness cases — campaigns good enough to be entered for effectiveness awards. They describe what tends to work over years; they don't guarantee a result for one company next quarter.

If runway is under about 12 months, survival comes first: put money where it returns cash inside the runway (activation, outbound, partners, pricing) and keep only a small, consistent brand presence. A brand plan that pays back in two years is no use to a company that has one year.

In a genuinely new category, where buyers don't yet know the problem has a solution, "brand" spend is partly category education — and SOV/SOM barely means anything when the category is tiny. Measure progress through problem awareness and search demand for the category, not share.

Low-price, high-intent products bought on the spot (a $20 tool found through search) can rationally sit nearer the activation end. And for a company with a few hundred possible accounts, "brand" may mean being famous inside those accounts — ABM with brand-building creative — rather than broad media.
""".trim(),
    ),

    Lesson("br5", "Judging creative", 7, """
After the size of the brand and the market, the quality of the creative work is one of the biggest drivers of marketing effectiveness. Peter Field's analysis of the IPA databank against the Gunn Report (Selling Creativity Short, 2016) found that highly creatively awarded campaigns were far more efficient at driving share growth per pound of spend than ordinary ones. His follow-up, The Crisis in Creative Effectiveness (2019), found that advantage had fallen sharply as award-winning work turned short-term and activation-led — creativity pays when it's used to build long-term memory. Yet in most companies, creative is judged by whoever is most senior in the room, by taste.

A CMO's job is to judge creative against the brief and the evidence, and to make the team's work better without doing it for them.

Start with the brief. Most bad creative is a bad brief. A good brief names one audience, one single-minded thing to communicate, the CEP or situation it should attach to, the brand assets to use, and how success will be judged. If the work misses, check the brief before the work.

Review against five questions:
1. Will anyone notice it? Attention is the entry fee. Does it stand out in the feed, the inbox, the conference hall — or does it look like category wallpaper?
2. Is it unmistakably ours? Distinctive assets early and prominent. If you cover the logo, could it be a competitor's ad?
3. Does it land one thing? One message, linked to a buying situation the buyer recognises. Three messages means none.
4. Does it make people feel something? Binet and Field found emotional creative works in B2B too — buyers are people with careers, fear and pride. Rational claims still need to be there for activation, but brand work that moves people is remembered.
5. Is it true and can we deliver it? Proof, accuracy, and a promise the product keeps.

Orlando Wood's research in Lemon argues that a lot of modern advertising has become flat — abstract, product-centred, voiceover-led — and less effective, while work with characters, a sense of place, dialogue and humour holds attention better. Useful lens: is there a person, a moment and a story here, or just claims?

How to give feedback:
- Against the brief, not your taste. "The brief asked for office managers on a Monday morning; this reads as an IT buyer" beats "I don't love it".
- Problems, not solutions. Tell the creative team what isn't working and why; let them solve it. Dictating fixes produces mediocre work.
- One consolidated round from one voice. Contradictory feedback from five stakeholders kills work.
- Protect brave work from committees. If it's on brief and tests well, defend it.

Test when stakes are high. Show finished or near-finished work to real buyers from the ICP (short surveys, attention testing tools, or 10 quick interviews): what do they remember, who do they think it's from, what do they think it's saying? Data beats opinions in the meeting.

For performance creative the questions shift: hook in the first second, clear offer, friction removed, many variants tested. But branding still matters — performance ads that don't build the brand leave value on the table.
""".trim(),
        listOf(
            "Check the brief before you judge the work.",
            "Review with the five questions: noticed, ours, one thing, feeling, true.",
            "Give one consolidated round of problems, not solutions.",
        ),
        listOf(
            QA("The CEO hates the new campaign. What do you judge it against?", "The brief and the evidence: noticed, unmistakably ours, one message tied to a buying situation, emotional impact, truth — then test with buyers if stakes are high."),
            QA("The agency presents three campaign routes. The CEO picks the one with the funniest line. What do you check before agreeing?", "Will it be noticed, is it unmistakably ours (assets early and prominent), does it land one message tied to a buying situation, does it make people feel something, and is it true? Funny that's unbranded builds someone else's brand."),
            QA("Why give problems instead of solutions?", "Dictated fixes produce mediocre work; creatives solve better when they understand what isn't working and why."),
            QA("The sales VP says 'our buyers are rational — no emotional ads'. How do you respond?", "Buyers are people with careers, fear and pride; Binet and Field found emotional brand work effective in B2B too. Keep the rational claims for activation, but let brand work make people feel something, or it won't be remembered."),
            QA("The new ads are clean: product shots, three claims, no people. Attention scores are low. What's the likely problem?", "It's 'flat' work in Orlando Wood's sense — abstract, claim-led, no people, place, dialogue or story. Add a scene buyers recognise and a human moment; keep the claims as support."),
        ),
        example = """
Agency presents a LinkedIn video for ShiftWell: smooth animation of a calendar, voiceover listing "AI-powered scheduling, multi-location support, insurance integration", logo at the end.

Your review, against the brief ("office managers at 5–30 practitioner clinics; own the double-booking moment"):
- Noticed: looks like every SaaS animation. Weak.
- Ours: logo only at the end; no distinctive asset in the first seconds. Weak.
- One thing: three features, no situation. Weak.
- Feeling: none.
- True: yes.

Feedback (one round): "This lists features to a generic buyer. The brief is the Monday-morning moment when an office manager finds two physios booked into one room and a patient waiting. We need that person and that moment, our room-grid icon in the first two seconds, and one line: no more double-booked rooms."

Second version: a 25-second scene, real office manager, real clinic, a patient tapping her watch. Tested with 40 office managers: 70% recalled ShiftWell (first version: 18%).
""".trim(),
        exercise = Exercise(
            "Find a real ad or homepage from a company in your niche. Review it with the five questions, then write the one-round feedback you'd give the creative team — problems, not solutions — against what you infer the brief to be.",
            listOf("Sharp use of the five questions", "Feedback tied to a brief", "Problems, not dictated fixes", "Taste and evidence both visible"),
        ),
        template = "brief",
        sources = listOf("Peter Field — Selling Creativity Short (IPA, 2016) and The Crisis in Creative Effectiveness (IPA, 2019)", "Les Binet & Peter Field — The Long and the Short of It (IPA)", "Orlando Wood — Lemon (IPA)", "Les Binet & Peter Field — The 5 Principles of Growth in B2B Marketing"),
        withAi = """
With AI producing creative options in volume, the CMO's judgment of creative matters more: choosing the few pieces that are noticed, unmistakably yours and true. Use the five questions on AI output the same way you would on an agency's. Insist on real people, real proof and distinctive assets; reject the flat, generic look generated work defaults to.
""".trim(),
        breaks = """
Your taste is not the buyer's taste. A CMO who overrides tested work because it doesn't feel premium enough is just another senior opinion. When your judgment and buyer evidence disagree, look hard at the evidence.

Direct-response and performance creative play by partly different rules: the hook, the offer and the friction matter more than story, and the right answer is found by testing many variants, not by reviewing one masterpiece. Don't judge a search ad or a retargeting ad by brand-film criteria.

Regulated categories (health, finance, legal) constrain claims and sometimes emotion. The five questions still apply, but "true" carries legal weight — involve compliance early in the brief, not at the end.

And creative quality doesn't fix the wrong audience, the wrong offer or too little spend. A brilliant ad seen by 2,000 people is a brilliant ad nobody remembers.
""".trim(),
    ),

    Lesson("br6", "Measuring brand without fooling yourself", 7, """
"Brand is unmeasurable" is how brand budgets get cut. "Brand is measured by impressions" is how they get wasted. A CMO needs a small set of brand measures that move before revenue and that the CEO can trust.

Three layers:

1. Memory among buyers (the cause).
- Prompted and unprompted awareness among ICP buyers — unprompted ("which scheduling tools for clinics can you name?") is the harder, more useful one.
- Mental availability: the share of buyers who link the brand to the category entry points you're building, compared with competitors (Romaniuk's mental market share, mental penetration and network size).
- Brand asset recognition: fame and uniqueness of your distinctive assets.
How: a short ICP survey every 6 or 12 months, the same questions each time. 150–300 respondents through a B2B panel or the client's lists. Keep it short, keep it identical.

2. Search and traffic signals (the early echo).
- Branded search volume and share of search against named competitors.
- Direct traffic and returning visitors.
- Mentions in AI assistants' answers to category questions.
Watch quarters, not weeks; B2B volumes are small and seasonal.

3. Commercial effects (the proof).
- Self-reported attribution: "how did you hear about us?" as an open question on forms and in calls.
- "Had you heard of us before?" recorded on every opportunity in the CRM — then compare win rate, cycle length and discount between known and unknown prospects.
- Win rate against named competitors over time.
- Price realisation: average discount and the share of deals closed at list.
- Cost of capture: branded vs non-branded search costs; cost per opportunity over time.

Put these on one brand page next to the main dashboard, reported quarterly with the trend. The story you're telling the board: memory is growing, search reflects it, and deals with known prospects close faster and at better prices.

Be careful with causality. Brand measures move with sales, seasonality, PR and the market. Look for consistent patterns across all three layers, and use natural experiments when you can: regions or segments where brand activity started earlier, or periods where it paused.

Avoid vanity measures: impressions, followers, video views and "engagement" say little about memory among the right buyers. They can be useful diagnostics for a channel, not proof of brand.
""".trim(),
        listOf(
            "Add 'had you heard of us before?' to every opportunity in the CRM.",
            "Run the same short ICP brand survey every 6–12 months.",
            "Report a quarterly brand page: memory, search, commercial effects.",
        ),
        listOf(
            QA("The board asks for proof brand spend works. What three layers do you show?", "Memory among buyers (awareness, CEP links), search signals (branded search, share of search), commercial effects (win rate, cycle and discount for known vs unknown prospects)."),
            QA("Sales refuses to fill in 'heard of us before?' on opportunities — 'it's admin'. Why fight for it?", "It's the cheapest way to see brand in sales data: comparing win rate, cycle and discount for known vs unknown prospects is what turns brand spend from belief into numbers the CFO accepts. Make it one required dropdown."),
            QA("Branded search jumped 40% in one week. What do you conclude?", "Nothing yet — B2B search is noisy and seasonal; look at quarterly trends and whether other layers move too."),
            QA("The agency's brand report leads with followers +60%. What do you ask them to report instead?", "Memory among the right buyers (unprompted awareness, CEP links), search signals (branded search, share of search) and commercial effects (known vs unknown win rate and discount). Followers say little about either."),
            QA("How to strengthen a causal claim about brand?", "Look for consistency across layers and use natural experiments: regions or segments where brand activity started earlier or paused."),
        ),
        example = """
ShiftWell brand page, Q4 (brand investment started in Q2):
- Unprompted awareness among clinic office managers (n=210): 7% → 12%. Market leader steady at 41%.
- Average CEPs linked among those aware of ShiftWell: 0.4 → 0.7.
- Share of search vs two main competitors: 11% → 15%.
- "Heard of us before" on new opportunities: 22% → 34%.
- Win rate known/unknown: 38% / 15% (within the same lead sources) — blended about 23%. Discount known/unknown: 9% / 18%.
- Branded search CPC: $2.10; category terms: $14.80 — every buyer who searches the name instead of the category saves about $12.70 a click.

Two sentences for the board: "More clinic managers now know us and think of us in the situations we're targeting, and it's visible in search. A third of new opportunities already knew us, and — comparing like-for-like lead sources — those deals close more than twice as often at half the discount."
""".trim(),
        exercise = Exercise(
            "Design the brand measurement plan for a company in your niche: the survey questions (and sample), the search signals, the CRM fields, and the one-page brand report you'd show the board each quarter, with the two sentences you'd hope to say after 12 months.",
            listOf("All three layers covered", "Feasible for the company's size and budget", "CRM-level commercial measures included", "Honest about causality and noise"),
        ),
        template = "board",
        sources = listOf("Jenni Romaniuk — Better Brand Health", "Les Binet — writing on share of search (IPA)", "Les Binet & Peter Field — The Long and the Short of It"),
        withAi = """
Agents can run the brand survey, code open answers, and monitor share of search and AI mentions cheaply each quarter. Keep the commercial layer — known vs unknown prospects' win rates, compared within the same lead sources — as the proof that matters to the CFO.
""".trim(),
        checked = "2026-12-12",
        breaks = """
For a company selling to a few hundred accounts, a statistically clean survey may be impossible: there aren't enough buyers to sample, and the ones there are won't answer. Lean on the commercial layer — deal-level "heard of us", win rates, discounts — and on qualitative interviews.

Share of search breaks down when volumes are tiny, when the brand name is a common word, or when the category isn't searched at all (new categories). Use it only where the numbers are big enough to see a trend.

Brand trackers can become theatre: expensive quarterly reports nobody acts on. If a measure wouldn't change a decision, drop it. Three numbers the CEO watches beat twenty the agency presents.

And no brand measure overrides the business. If brand metrics rise while pipeline, win rate and price don't, something is wrong with the strategy, the product or the measurement — not with the board's patience.
""".trim(),
    ),
))
