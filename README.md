## Course name: Introduction to mobile system L1
#### Lab number: From 12-15 (SET 5)
#### Student name: Samborska Anastasiia
#### Student ID: 55936
#### Short description of the app: This app is a simple maze game where the player moves between rooms using directional buttons. Each room uses a bitmask to define available exits (left, right, up, down).
#### Describe the hardest technical issue you faced and how you solved it: The hardest issue was that the original maze configuration was not solvable, because there was no valid path to the end room. I analyzed the bitmask logic of each cell and found that some movements were blocked due to one-way directions. I fixed the problem by adjusting the bitmask of one cell to ensure at least one valid path to the goal.
#### Note: the screenshots in the screenshots folder.

### java classes: (app -> src -> main -> java -> com.example.lab5)
- MainActivity
- GameActivity
- ResultActivity

### layout: 
- activity_game.xml
- activity_main.xml
- activity_result.xml