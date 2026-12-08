# Portfolio Part 1: Component Brainstorming

- **Name**: Kelaiah Evans
- **Dot Number**: evans.3211
- **Due Date**: 12/9 @ 3:10 PM EST?

## Pre-Assignment

> Before you jump in, we want you to take a moment to share your interests
> below. Use this space to talk about your career goals as well as your personal
> hobbies. These will help you clarify your values before you start
> brainstorming. Plus it helps us get to know you better! Feel free to share
> images in this section.

I have interests in pc's, gaming, and rollerskating. I love playing video games
everyday after class (if i even can with how much time school takes up), and then
if it isnt too late, hopping on my rollerskates and skating near connecting grounds.
I also love to draw digitally and watch anime. I hope I can secure an internship this summer
or the next that goes into IT design, software engineering, or data analytics.

### Component Designs

> Please use this section to share your designs.

- Component Design #1: RollerSkates
  - **Description**:
      - The purpose of this component is to model a roller skating/blading session that
        accumulates distance skated and records the tricks landed during that session. With
        this design it would be possible for rollerskaters to track how many miles skated.
  - **Kernel Methods**:
    - void addDistance(double miles): adds miles to the distance skated in this
      double totalDistance(): reports the total distance skated in this
      void recordTrick(String name): records one landing of the trick name in this
      int trickCount(String name): reports how many times name was landed in this
  - **Secondary Methods**:
    - double averageSpeed(double hours): reports totalDistance divided by hours
      String mostLandedTrick(): returns the name of the trick landed most often in this
      int totalTricks(): reports the total number of tricks landed across all trick names in this
      void combine(RollerSkateSession other): adds the distance and tricks of other into this
  - **Additional Considerations** (*note*: "I don't know" is an acceptable
    answer for each of the following questions):
    - Would this component be mutable? Answer and explain:
      - i dont know
    - Would this component rely on any internal classes (e.g., `Map.Pair`)?
      Answer and explain:
      - maybe, because the trick counts could map a trickname to a count, but
      the kernal methods i have only take string int and double
    - Would this component need any enums or constants (e.g.,
      `Program.Instruction`)? Answer and explain:
      - i dont know
    - Can you implement your secondary methods using your kernel methods?
      Answer, explain, and give at least one example:
      - yes the kernal methods let me read and add distance and record trick counts.
        combine for example, can iterate others tricks, calling recordTrick on
        on this

- Component Design #2: SteamLibrary
  - **Description**:
    - The purpose of this component is to model a collection of video games
      along with the playtime accumulated for each game.
  - **Kernel Methods**:
    - void addGame(String title): adds the game title to this with zero playtime
      void removeGame(String title): removes the game title from this
      void addPlaytime(String title, int minutes): adds minutes of playtime to the game title in this
      int playtime(String title): reports the playtime of the game title in this
      boolean contains(String title): reports whether title is in this
      int size(): reports the number of games in this
  - **Secondary Methods**:
    - int totalPlaytime(): reports the sum of playtime across all games in this
      String mostPlayed(): returns the title of the game with the greatest playtime in this
      void merge(SteamLibrary other): adds the games and playtime of other into this
  - **Additional Considerations** (*note*: "I don't know" is an acceptable
    answer for each of the following questions):
    - Would this component be mutable? Answer and explain:
      - yes because values change and can be edited.
    - Would this component rely on any internal classes (e.g., `Map.Pair`)?
      Answer and explain:
      - yes map would be useful to keep playtime and game together
    - Would this component need any enums or constants (e.g.,
      `Program.Instruction`)? Answer and explain:
      - i dont know
    - Can you implement your secondary methods using your kernel methods?
      Answer, explain, and give at least one example:
      - Yes. The kernel allows reading each game's playtime.
        For example, mostPlayed iterates the games, calls playtime on each,
        and returns the title holding the running maximum.

- Component Design #3: StateOfPlay
  - **Description**:
    - models the current input state of a game controller: which buttons are
      held down and how many times each button has been pressed overall
  - **Kernel Methods**:
    - void press(String button): marks button as held down in this and increments its press count
      void release(String button): marks button as no longer held down in this
      boolean isPressed(String button): reports whether button is currently held down in this
      int pressCount(String button): reports how many times button has been pressed in this
  - **Secondary Methods**:
    - boolean isCombo(Set<String> buttons): reports whether every button in buttons is currently held down in this
      int totalPresses(): reports the sum of press counts across all buttons in this
      String mostUsedButton(): returns the button with the greatest press count in this
      void releaseAll(): releases every currently held button in this
  - **Additional Considerations** (*note*: "I don't know" is an acceptable
    answer for each of the following questions):
    - Would this component be mutable? Answer and explain:
      - i dont know
    - Would this component rely on any internal classes (e.g., `Map.Pair`)?
      Answer and explain:
      - i dont know
    - Would this component need any enums or constants (e.g.,
      `Program.Instruction`)? Answer and explain:
      - i dont know
    - Can you implement your secondary methods using your kernel methods?
      Answer, explain, and give at least one example:
      - yes because the kernal has held state and counts for how many times
      a button is pressed. For example, isCombo returns false when isPressed
      is not valid

## Post-Assignment

The following sections detail everything that you should do once you've
completed the assignment.


### Submission

<!-- TODO: read the submission instructions then delete this comment -->

If you have completed the assignment using this template, we recommend that
you convert it to a PDF before submission. If you're not sure how, check out
this [Markdown to PDF guide][markdown-to-pdf-guide]. However, PDFs should be
created for you automatically every time you save, so just double check that
all your work is there before submitting. For future assignments, you will
just be submitting a link to a pull request. This will be the only time
you have to submit any PDFs.

<!-- TODO: upload a PDF of this document and the CHANGELOG to Carmen then delete this comment -->


### Assignment Feedback

If you'd like to give feedback for this assignment (or any assignment, really),
make use of [this survey][survey]. Your feedback helps make assignments
better for future students.

<!-- TODO: follow the link to share your feedback then delete this comment -->

[example-components]: https://therenegadecoder.com/code/the-never-ending-list-of-small-programming-project-ideas/
[markdown-to-pdf-guide]: https://therenegadecoder.com/blog/how-to-convert-markdown-to-a-pdf-3-quick-solutions/
[survey]: https://forms.gle/dumXHo6A4Enucdkq9
