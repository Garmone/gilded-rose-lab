# Lab 03: Gilded Rose, a refactoring kata

This lab is part of the course **Software Engineering** at Universidad San Jorge, Zaragoza. It is built on the [Gilded Rose Refactoring Kata](https://github.com/emilybache/GildedRose-Refactoring-Kata) by Emily Bache, originally created by Terry Hughes. The production code in `src/main` is hers, unchanged. The tests and this statement are ours. See [License](#license).

You work in pairs, one laptop per pair.

## Before class: setup in two minutes

1. **One of you** forks this repository with the **Fork** button, into your own account. Then add your partner as a collaborator: **Settings > Collaborators > Add people**.
2. Both of you clone the fork:

   ```
   git clone https://github.com/<your-username>/gilded-rose-lab.git
   cd gilded-rose-lab
   ```

3. Check that you have a JDK, version 17 or newer:

   ```
   java -version
   ```

   If the command is not found or the version is lower than 17, install **Temurin 21** from [adoptium.net](https://adoptium.net) and open a new terminal.

4. Run the tests:

   | System | Command |
   |---|---|
   | macOS, Linux, Git Bash | `./mvnw test` |
   | Windows (PowerShell or cmd) | `.\mvnw.cmd test` |

   You do not need to install Maven: `mvnw` downloads it the first time, together with JUnit (about 25 MB). After that it runs offline. You should see:

   ```
   Tests run: 36, Failures: 0, Errors: 0, Skipped: 5
   BUILD SUCCESS
   ```

5. Open the folder in **IntelliJ IDEA** (*File > Open*, pick the folder that contains `pom.xml`) or in **VS Code** with the *Extension Pack for Java*. Both detect the project on their own, and both let you run a test by clicking the green arrow next to it.

Switch off AI assistants (chat, agents, code completion that writes whole blocks) for this lab. The point is what **you** notice in this code, and an assistant would notice it for you.

The repository helps with that. `.vscode/settings.json` turns off the AI features of VS Code for this project, and `.noai` does the same for the AI Assistant in IntelliJ. `AGENTS.md`, read through `CLAUDE.md` by Claude Code, asks coding agents to act as a tutor: they can ask you questions and explain errors, but they do not write the code for you. None of this stops you, and it is not meant to. When the lab is over, you can delete those files.

## The inn

> Adapted from Emily Bache's [requirements specification](https://github.com/emilybache/GildedRose-Refactoring-Kata/blob/main/GildedRoseRequirements.md).

Hi and welcome to team Gilded Rose. As you know, we are a small inn with a prime location in a prominent city, run by a friendly innkeeper named Allison. We also buy and sell only the finest goods. Unfortunately, our goods are constantly degrading in `quality` as they approach their sell-by date.

We have a system in place that updates our inventory for us. It was developed by a no-nonsense type named Leeroy, who has moved on to new adventures. Your task is to add a new feature to our system so that we can begin selling a new category of items. First, an introduction to our system:

- All items have a `sellIn` value, the number of days we have left to sell the item
- All items have a `quality` value, how valuable the item is
- At the end of each day our system lowers both values for every item

Pretty simple, right? Well, this is where it gets interesting:

- Once the sell-by date has passed, `quality` degrades twice as fast
- The `quality` of an item is never negative
- **"Aged Brie"** actually increases in `quality` the older it gets
- The `quality` of an item is never more than `50`
- **"Sulfuras"**, being a legendary item, never has to be sold and never decreases in `quality`
- **"Backstage passes"**, like Aged Brie, increase in `quality` as the concert approaches. `quality` increases by `2` when there are `10` days or less, and by `3` when there are `5` days or less, but it drops to `0` after the concert

We have recently signed a supplier of conjured items. This requires an update to our system:

- **"Conjured"** items degrade in `quality` twice as fast as normal items

Feel free to make any changes to the `updateQuality` method and add any new code, as long as everything still works correctly. However, do not alter the `Item` class or the `items` field, as those belong to the goblin in the corner, who will insta-rage and one-shot you because he does not believe in shared code ownership.

Just for clarification: an item can never have its `quality` increase above `50`. However, "Sulfuras" is a legendary item, and as such its `quality` is `80` and it never alters.

## What is in the repository

| File | What it is |
|---|---|
| `src/main/java/com/gildedrose/GildedRose.java` | Leeroy's code. This is what you change |
| `src/main/java/com/gildedrose/Item.java` | The goblin's class. Do not touch it |
| `src/test/java/com/gildedrose/GildedRoseTest.java` | 31 tests that describe what the code does **today**, quirks included. They are your safety net |
| `src/test/java/com/gildedrose/ConjuredItemTest.java` | 5 tests for the new Conjured items, switched off with `@Disabled` |

A test is a small piece of code that runs your code with a known input and checks the result. This one creates a normal item with 0 days left and quality 20, runs one day at the inn, and checks that the item now has -1 days left and quality 18:

```java
@Test
void loseTwoQualityPointsOnceTheSellByDateHasPassed() {
    Item item = afterOneDay(NORMAL_ITEM, 0, 20);

    assertItem(item, -1, 18);
}
```

If you change `GildedRose.java` and the behaviour changes, at least one test turns red and tells you which one and why. If all tests are green, the behaviour they describe is still there.

## How the session runs

| Phase | Time | You start from | What you do |
|---|---|---|---|
| 0. The kata and the question | 15 min | | Together, with the professor |
| 1. First try | 15 min | Leeroy's code, on `master` | Add Conjured items, then save them on the branch `first-try` |
| 2. Clean it up | 40 min | Leeroy's code again, back on `master` | Refactor `GildedRose.java` without changing what it does. No Conjured yet |
| 3. Second try | 10 min | Your code from phase 2, on `master` | Add Conjured items again |
| 4. Debrief | 15 min | | Together, with the professor |

### Phase 1: first try

Delete the `@Disabled` line in `ConjuredItemTest.java` and change `GildedRose.java` until the five Conjured tests pass and the other 31 are still green. No hints.

When the time is up, save what you have on a branch, finished or not, and go back to the original code:

```
git switch -c first-try
git add .
git commit -m "Try to add Conjured items to the original code"
git switch master
```

### Phase 2: clean it up

You are back on `master`, with Leeroy's original code: your Conjured attempt is safe on `first-try`. Forget Conjured for now. Change how `GildedRose.java` is written, **without changing what it does**. This is called refactoring. The goal: when you add Conjured items again in phase 3, it takes you minutes. Start with whatever slowed you down in phase 1. There is no checklist: you decide what makes the code easier to change. Rules:

1. Run the tests after every change, however small
2. All green: commit, with a message that says what you improved
3. Red, and you do not see why within a minute: throw the change away with `git restore .` and take a smaller step
4. Do not touch `Item.java` or the tests
5. Do not add Conjured items yet

You do not have to finish. Five small green commits are worth more than one big change that never turns green.

### Phase 3: second try

Stay on `master`, on top of your phase 2 commits. Delete the `@Disabled` line again and add Conjured items, this time to your clean version. Compare with your `first-try` branch: how many lines did you have to touch each time?

When you are done, commit and push both branches:

```
git push --all origin
```

## Deliverable

**By Monday 30/11 at 23:59**, each of you submits the URL of your pair's fork in the PDU. Both of you submit the same URL.

The lab is graded pass or fail. It passes when the fork has at least one refactoring commit on `master` and `./mvnw test` is green there. The quality of the refactoring is not graded: what you notice along the way is the point of the lab, and on 14/12 you continue from your own code. There are hundreds of solutions to this kata online. Copying one would get you a pass and leave you nothing to work with on 14/12.

## License

The kata (the code in `src/main` and the requirements text) is copyright (c) 2015 Emily Bache, released under the MIT License: see [`LICENSE`](LICENSE). The tests and this statement are by the Software Engineering teaching team at Universidad San Jorge, released under the same license. The Maven Wrapper (`mvnw`, `mvnw.cmd`) is from the Apache Software Foundation, under the Apache License 2.0.
