FROM eclipse-temurin:21-jdk

WORKDIR /app
COPY . .

RUN mkdir -p out && javac -d out $(find . -name "*.java")

ENV PORT=8081
EXPOSE 8081

CMD ["java", "-cp", "out", "solid.ApiServer"]
