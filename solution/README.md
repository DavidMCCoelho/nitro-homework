# nitro-homework

This is my solution to Nitro's problem.
This solution was created as a reply to Emmet Carroll's writing exercise:

To prepare for your technical interview, choose one of the following options:
- We have provided the outline of a take-home technical challenge below. You can choose to follow that technical challenge and submit it to us, and we will use this during your technical interview.
- If you own an open-source project that you would like to use as the basis for your technical interview, submit the URL to us in advance of the interview and be prepared to talk through
  the project in detail.
- Come to the interview prepared to speak about a project you have worked on previously. This should be a project that you have personally worked closely on and can speak about in
  extreme detail, from architectural design to implementation details.

There is no advantage or disadvantage to choosing any of these options.

### Technical Challenge
The purpose of this challenge is to get some insights into your problem-solving skills and into your
ability to write quality code. You can take as little or as much time as you like to complete it, though
our expectation is that it should not take more than 4 hours. You can choose where you focus the
most. The things we will look for in a submitted project are:

- cleanly laid out project structure.
- Documentation – a README.
- A working project!

You may use whatever parts of your chosen language’s core library you like, as well as relying on 3<sup>rd</sup>
party libraries. Be prepared to discuss your choices.

If you choose to use AI in assembling your solution, please be transparent about this either in your
project documentation or in your interview. At Nitro, we are excited about the possibilities that AI
tooling provides. We want to talk to you about how you use AI in your work.

**Create a console program that will answer the following question:**

The Wizard World [API](https://wizard-world-api.herokuapp.com/swagger/index.html) includes several endpoints that expose
all kinds of information relating to the [Harry Potter](https://en.wikipedia.org/wiki/Harry_Potter) universe. The [elixir](https://wizard-world-api.herokuapp.com/Elixirs)
endpoint gives details of all the elixirs (potions) that can be created in the universe. The [ingredients](https://wizard-world-api.herokuapp.com/ingredients)
endpoint lists all ingredients.

Using these endpoints write a simple program or CLI that allows a user to provide a set of
ingredients that they have available and from that, generate list of the elixirs that can be created
from these ingredients.