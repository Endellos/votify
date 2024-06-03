# <center> Votify </center>
## <center> Docker instructions: </center>


## Project Overview
  Votify is an innovative project aimed at engaging young people in local elections through a unique Phygital (physical 
+ digital) approach. This initiative is a collaborative effort among students and industry partners organizations private or piblic.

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
```shell
docker stop $(docker ps -aq)
```
*--->to build a Docker image with the name votify_db:based on the docker file in this directory .*
```shell
docker build -t votify_db .
```
*--->Create a container and map its port to 5434:5432 on my machine*
```shell
docker create --name votify_db_container -p 5435:5432 votify_db
```
*--->Start the container:*
```shell
docker container start votify_db_container
```
*--->Postgres username: spring / password: spring*

## Testing
To run all tests from the terminal:
`` ./gradlew test
``



[//]: # (navigating through different pages of the website.)

in order to access the index page on the localhost access the link below.
[http://localhost:8080/](http://localhost:8080/)

on the landing page you will see 2 options in the nav bar , login and home.
once user click on login he/she can log into their account using the credentials provided in the database.

if you dont have an account already you can create one by clicking on the register button on the login page.
there you need to enter your information and sign up in order to have an account.

if you are accessing the website on the localhost you can always use the following credentials in order to login.

username: hamedAdmin
password: test



[//]: # (navigating through different pages of the website.)

