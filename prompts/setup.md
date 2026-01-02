### Background
I am creating a website to track my workouts and progress.

### Structure
The website will have the following capabilities:
- Create exercises (name, area (push, pull, legs), type (compound, isolation), muscles worked, equipment (barbell, dumbbell, bodyweight), optional link to how to perform the exercise)
- Create workouts (Area (push, pull, legs), exercises (with sets and reps and weight - also specified warmup or not), date)
- View all workouts
- View details of individual workout
- Edit individual workout

### What needs to happen
- Create a database to store exercises and workouts
- Create a rest api to allow for exercises to be CRUD
- Create a rest api to allow for workouts to be CRUD

### Rules
- I need a comprehensive test suite to test this functionality
- I need a dockerfile to containerize this application
- I need a docker-compose file to run this application with the database
- I need a dockerised postgres database to test and run this application locally
- I need a proper structure for the application with a controller, service, repository and model for each entity 

### What to do first
I want to create the structure of the application first before we do anything else. Please recommend an appropriate structure for the application and explain why you think it is the best structure for this application. Ensure the structure is follows all the SOLID and OOPS principles. I need it to be open to extension, should I want to expand the functionality further in the future. 