# Votify

## Docker Instructions

## Project Overview
Votify is an innovative project aimed at engaging young people in local elections through a unique Phygital (physical + digital) approach. This initiative is a collaborative effort among students and industry partners organizations private or public.

## Project Members
- Josiane Popa
- Omar Hammad
- Margarita Stoyanova
- Artem Diakunchak
- Romaniukha Leonid
- Hamed Mahdavi Far

## Docker Instructions

To facilitate the development and deployment process, we utilize Docker. Follow these instructions to manage your Docker environment for Votify.


### Stopping Other Containers
To prevent any conflicts, you might need to stop other Docker containers running on your system:
```sh
docker stop $(docker ps -aq)
```

### pulling the postgress image
```sh
docker pull postgres:latest
```

### run a container with the postgress image
```sh
docker run -d --name votify_db_container -p 5435:5432 -e POSTGRES_DB=votify_db -e POSTGRES_USER=spring -e POSTGRES_PASSWORD=spring postgres:latest
```

### next you need to make a container for testing the application
```sh
docker run -d --name test-db -p 12223:5432 -e POSTGRES_DB=votify-test -e POSTGRES_USER=votify-test -e POSTGRES_PASSWORD=votify-test postgres:16.1-alpine
```
### After this stage, you can run the application by going to the main class and running the application entry point.
### In the console, you are going to see 4 links:

1. **The main link to the application on the localhost:** [http://localhost:8080](http://localhost:8080)
2. **The application link to the website that can be accessed here as well:** [https://votify.be](https://votify.be)
3. **The link to the registration page in case you don't have an account:** [https://votify.be/register](https://votify.be/register)
4. **The link to the login page in case you already have an account:** [https://votify.be/login](https://votify.be/login)

### You can still use the following account in order to login to the application:
- **Username:** `hamedAdmin`
- **Password:** `test`


# if you want to login as a facilitator you can use the following account:
- **Username: `josie`
- **Password: `test`
- there you can see a list of installations and then you can cjhoose the installation and start the flow.
- you can start answering questions of the flow

# if you want to see all organizations and have the votify admin right for deleting and blocking organizations you need to use the following credentials:
- **Username: `votify`
- **Password: `test`


### if you decided to register password need tohave the following pattern: @Admin1234
### username can be your email address

### After login, you will be led to the main page of the application. This page belongs to the user that is the admin of the organization. You can see a settings panel with the following items:

1. **Setting**: The current page that you are already in.
    - Change the organization password
    - Read the organization description
    - See the organization type and modify this information

2. **Statistics**: The statistics page that shows the statistics of the organization and information of the projects, users, etc.

3. **Organization Users**: The page that shows the users of the organization.
    - Next to each user, there is a bin icon, and by clicking on that, you can delete the user from the organization.
    - There is also a plus sign that you can click on to add a new user to the organization. Users are facilitators in this case.

4. **Manage Installations**: Once you click on manage installations, you can see a list of installations that the organization has. You can see the city where this installation is located, the country, as well as the type of the place (whether it is a school or hospital, etc.).
    - In each row, there is a bin icon that you can click on to delete the installation from the organization.
    - There is also a plus sign on the top right side of the page that you can click on to add a new installation to the organization.
    - When you want to add an installation, you are led to another page where you provide the new installation information (city, country, and type of the place). Once you add the installation, you will be led to the installation page where you can see the new installation being added to the organization.

5. **Answer Statistics**: When you click on answer statistics, you will be led to a page where you can see the list of flows. You can click on each flow and see the content of the flow. Each flow has one to many questions. The question type is mentioned in the same row.
    - There is a button related to each question named "See Result". By clicking on "See Result", you can see the statistics of the question.

In each page, there is a small navbar by which you can easily go back to the projects or home page.

- If you click on the home page, you will be redirected to the settings panel again.
- If you click on the projects, you will be redirected to the projects page where you can see the list of projects that the organization has. Here, you can add a new project by clicking on the new project button.

When you click on the new project, you can see a form that contains 4 input fields:
- Title
- Description
- Deadline of the project (a date on which the project will be closed)
- Background (related to the project photo that can be uploaded)

The project description is basically the reason this project is being created.

### After you create the project, you will be redirected to a page where you can add new subthemes to the project.
Subthemes have title and description fields.

After creating the subtheme, you can add a flow to the subtheme.
Flow is where all the questions are taking place and they will be answered there.


### when you go to the projects page
- You can see the list of projects that the organization has.
- you can enter the projects and see their flows
- in this page you can delete flows
- add one informative statement to the flow and edit it anytime you wish.
- you can export the raw data related to the flow in csv format.


