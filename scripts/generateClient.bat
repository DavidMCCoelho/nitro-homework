@echo off

goto skipSwaggerCodegenBuild
	cd ..
	if not exist swagger-codegen git clone git@github.com:swagger-api/swagger-codegen.git
	cd swagger-codegen
	git checkout v3.0.75
	mvn clean install
:skipSwaggerCodegenBuild

rem goto skipSwaggerCodegenDownload
	curl -o swagger-codegen-cli.jar https://repo1.maven.org/maven2/io/swagger/codegen/v3/swagger-codegen-cli/3.0.75/swagger-codegen-cli-3.0.75.jar
:skipSwaggerCodegenDownload

md wizard-world-api-client
cd wizard-world-api-client
curl -o wizard-world-api.swagger.json http://wizard-world-api.herokuapp.com/swagger/v1/swagger.json
java -jar ..\swagger-codegen-cli.jar generate ^
	-i wizard-world-api.swagger.json ^
	-l java ^
	-o .
cd ..
del .\swagger-codegen-cli.jar
