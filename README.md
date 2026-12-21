# Student Management — Java, Maven, MySQL, Docker Compose

Local learning project; root access and unencrypted JDBC are for the isolated local Docker network only.

## PowerShell setup
1. Stop any previous MySQL container using `mysql-data` or port 3307 (e.g. `docker stop mysql-new`).
2. Run `docker volume create mysql-data` (reuses an existing named volume).
3. Run `Copy-Item .env.example .env` and edit `.env` with your existing MySQL password (or choose a strong password for a new volume).
4. Run `docker compose build`.
5. Run `docker compose up -d mysql`.
6. Run `docker compose run --rm java-app`. Choose 2 to display records. The app creates the table if missing.
7. Run `docker compose down` after exiting. External volume is preserved.

Existing volumes retain original users/passwords. If remote root access was disabled in your existing database, configure a dedicated JDBC user and adjust DB_USER/DB_PASSWORD before running. Never run two MySQL servers on the same volume.

## GitHub
Create an empty repository, then run:
```
git init
git add .
git status
git commit -m "Add Dockerized student management"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/student-management.git
git push -u origin main
```
Ensure `.env` is not staged.

## Docker Hub
Create a repository called student-management on Docker Hub.
```
docker login
docker tag student-management:local YOUR_DOCKERHUB_USERNAME/student-management:v1
docker push YOUR_DOCKERHUB_USERNAME/student-management:v1
```
On another machine, clone the GitHub repository, create the volume, configure `.env` with the password and set APP_IMAGE to the published image name. Then:
```
docker compose pull
docker compose up -d mysql
docker compose run --rm --no-deps java-app
```
Wait until MySQL is healthy before the final command. Database records are not included in the image or Git repository.

References: https://docs.docker.com/compose/ ; https://docs.docker.com/docker-hub/ ; https://dev.mysql.com/doc/connector-j/en/connector-j-installing-maven.html
