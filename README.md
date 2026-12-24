# Pillarboxd Backend
  
Backend source code of Pillarboxd

## Prerequisites
- **Java Development Kit (JDK) 25**
  
An `.env.example` file is provided as a template. Copy it and configure your own environment variables for development and/or production.

You can create either or both of the following files:

- `.env.development`
- `.env.production`

You don't need both files. For example, if you only intend to run the development profile, you don't need to configure production environment variables, and vice versa.

You can activate either Maven profile by passing the following argument:

```bash
-Pdevelopment
```  

or:

```bash
-Pproduction
```  

> Note: Make sure your environment files are excluded from version control. Only .env.example should be committed.

## Development

Open a terminal in the project's root directory and run:

#### Unix/Unix-like
```bash
./mvnw spring-boot:run -Pdevelopment
```  

#### Windows
```pwsh
.\mvnw.cmd spring-boot:run -Pdevelopment
```  

To run tests:

#### Unix/Unix-like
```bash
./mvnw test -Pdevelopment
```  

#### Windows
```pwsh
.\mvnw.cmd test -Pdevelopment
```  

> Replace `development` with `production` if you wish to run the production profile.

## Production Build

To run the test suite with coverage:

#### Unix/Unix-like
```bash
./mvnw clean verify -Pproduction
```  

#### Windows
```pwsh
.\mvnw.cmd clean verify -Pproduction
```

`verify` already compiles the application! This is the recommended command for a production build.

To compile the application without tests:

#### Unix/Unix-like
```bash
./mvnw clean package -Pproduction
```  

#### Windows
```pwsh
.\mvnw.cmd clean package -Pproduction
```

> Replace `production` with `development` if you wish to compile using the development profile.

---

After compiling, a JAR file will be generated in the target/ directory.  

You can run the generated JAR directly by exporting the environment variables from the corresponding .env file.

#### Unix/Unix-like
```bash
(set -a; source .env.production; set +a; java -jar target/pillarboxd-[version].jar)
```

#### Windows
```pwsh
Get-Content .env.production | Where-Object { $_ -match '^[^#].*=' } | ForEach-Object { $k, $v = $_ -split '=', 2; [Environment]::SetEnvironmentVariable($k.Trim(), $v.Trim().Trim('\"'''), 'Process') }; java -jar target\pillarboxd-[version].jar
```

Replace `.env.production` with `.env.development` when running the development configuration.

## Tech Stack

- **Language:** Java
- **Framework:** Spring Boot
- **Build Tool:** Maven
- **Testing:** JUnit, Mockito, JaCoCo
- **Database:** PostgreSQL
- **Database Migrations:** Flyway