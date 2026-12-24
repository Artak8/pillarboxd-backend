# Pillarboxd Backend
  
Backend source code of Pillarboxd

**PREREQUISITES**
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

## Running

Open a terminal in the project's root directory and execute the following command.

#### Unix/Unix-like
```bash
./mvnw clean test spring-boot:run -Pdevelopment
```  

#### Windows
```pwsh
.\mvnw.cmd clean test spring-boot:run -Pdevelopment
```  

> Replace `development` with `production` if you wish to run the production profile.

## Compiling
  
Open a terminal in the project's root directory and execute the following command.

#### Unix/Unix-like
```bash
./mvnw clean verify -Pdevelopment
```  

#### Windows
```pwsh
.\mvnw.cmd clean verify -Pdevelopment
```

> Replace `development` with `production` if you wish to compile using the production profile.

---

After compiling, a JAR file will be generated in the target/ directory.  

You can run the generated JAR directly by exporting the environment variables from the corresponding .env file.

#### Unix/Unix-like
```bash
(set -a; source .env.development; set +a; java -jar target/pillarboxd-[version].jar)
```

#### Windows
```pwsh
Get-Content .env.development | Where-Object { $_ -match '^[^#].*=' } | ForEach-Object { $k, $v = $_ -split '=', 2; [Environment]::SetEnvironmentVariable($k.Trim(), $v.Trim().Trim('\"'''), 'Process') }; java -jar target\pillarboxd-[version].jar
```

Replace `.env.development` with `.env.production` when running the production configuration.

> Note: Make sure your environment files are excluded from version control. Only .env.example should be committed.