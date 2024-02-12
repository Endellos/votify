# <center> Votify </center>
## <center> Docker instructions: </center>
*--->to stop other containers running:*
```shell
docker stop $(docker ps -aq)
```
*--->to build a Docker image with the name votify_db:based on the docker file in this directory .*
```shell
docker build -t votify_db .
```
*--->Create a container and map its port to 5434:5432 on my machine*
```shell
docker create --name votify_db_container -p 5434:5432 votify_db
```
*--->Start the container:*
```shell
docker container start votify_db_container
```
*--->Postgres username: spring / password: spring*