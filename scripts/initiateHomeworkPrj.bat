call mvn archetype:generate -DgroupId=org.example.app -DartifactId=homework -DarchetypeArtifactId=maven-archetype-quickstart -DarchetypeVersion=1.5 -DinteractiveMode=false
cd homework

git init
git remote add origin git@github.com:DavidMCCoelho/nitro-homework.git
git fetch
git checkout main
git branch --set-upstream-to=origin/main main
git add pom.xml src
