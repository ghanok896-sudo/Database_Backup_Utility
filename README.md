
1. Project Title
# Database Backup Utility
A Java 21 command-line application for performing database backup and restore operations across MySQL, PostgreSQL, MongoDB, and SQLite, with local storage, compression, validation, and Amazon S3 cloud storage support.


## 2. Project Description
The Database Backup Utility is a Java 21 command-line application designed to provide a centralized solution for database backup and restore operations.

The application supports multiple database management systems, including:
- MySQL
- PostgreSQL
- MongoDB
- SQLite

The utility is designed to simplify database backup management by providing database-specific backup and restore operations through a common command-line interface.

### Key Capabilities
- Test database connectivity
- Create database backups
- Restore databases from backup files
- Compress backup files using GZIP
- Validate backup files
- Store backups locally
- Upload backups to Amazon S3
- Download backups from Amazon S3
- Generate timestamp-based backup filenames
- Handle database and file operation errors
- Provide logging and operation status messages
- Support command-line operations
- Protect database and AWS credentials from source code

## 3. Objectives
The main objectives of the Database Backup Utility are:
1. Support multiple database management systems.
2. Provide reliable database backup operations.
3. Provide database restore operations.
4. Test database connectivity before backup and restore operations.
5. Compress backup files to reduce storage requirements.
6. Validate generated backup files.
7. Store backup files in local storage.
8. Upload backup files to Amazon S3 cloud storage.
9. Download backup files from Amazon S3 when required.
10. Provide timestamp-based backup file naming.
11. Handle database, file, process, compression, and cloud-storage errors.
12. Provide clear logging and operation status messages.
13. Provide a command-line interface for database backup operations.
14. Keep database and AWS credentials outside the source code.
15. Provide a modular architecture that can be extended to support additional databases and storage providers.


## 4. Features
The Database Backup Utility provides the following features:

### Database Support
- MySQL backup and restore
- PostgreSQL backup and restore
- MongoDB backup and restore
- SQLite backup and restore

### Backup Management
- Database connection testing
- Full database backup
- Timestamp-based backup filenames
- Backup file validation
- Backup size verification
- Backup status reporting

### Compression
- GZIP compression of backup files
- Verification of compressed backup files
- Optional removal of the original uncompressed backup

### Storage
- Local backup storage
- Organized backup directories
- Amazon S3 cloud storage
- S3 backup upload
- S3 backup download

### Command-Line Operations
- Display application help
- Test database connections
- Execute backup operations
- Execute restore operations
- Manage backup-related operations through the command line

### Reliability and Error Handling
- Database connection error handling
- External command execution error handling
- File and directory validation
- Backup process exit-code verification
- Empty or invalid backup detection
- Compression error handling
- Amazon S3 error handling
- Clear success and failure messages

### Security
- Database credentials are kept outside source code
- AWS credentials are obtained through supported external credential providers
- Secrets are not intended to be stored in GitHub
- Sensitive information is not included in application logs

### Testing
- Unit testing with JUnit 5
- Mock-based testing with Mockito
- Database backup and restore testing
- Compression testing
- Backup validation testing
- Amazon S3 integration testing

## 5. Technology Stack
| Technology | Purpose |
|---|---|
| Java 21 | Application development |
| Maven | Build and dependency management |
| MySQL | Database backup and restore |
| PostgreSQL | Database backup and restore |
| MongoDB | Database backup and restore |
| SQLite | Database backup and restore |
| AWS SDK for Java 2.x | Amazon S3 integration |
| Amazon S3 | Cloud backup storage |
| Java NIO | File and directory operations |
| Java ProcessBuilder | Execution of external database utilities |
| Java Time API | Date and timestamp handling |
| JUnit 5 | Unit and integration testing |
| Mockito | Mock-based testing |
| Git | Version control |
| GitHub | Source-code repository |

## 6. System Requirements
Before installing and running the Database Backup Utility, make sure the following software is installed and configured.

### Required Software
| Software | Requirement |
|---|---|
| Java | Java 21 or compatible JDK |
| Maven | Maven 3.9+ recommended |
| Git | Required for source-code management |
| Operating System | Windows, Linux, or macOS |

### Database Requirements
Depending on the database you want to back up, install the corresponding database server and command-line tools.

| Database | Required Tool |
|---|---|
| MySQL | `mysqldump` and `mysql` |
| PostgreSQL | `pg_dump`, `pg_restore`, and `psql` |
| MongoDB | `mongodump` and `mongorestore` |
| SQLite | SQLite database file and SQLite tools if required |

### AWS Requirements
For Amazon S3 cloud storage:

- An AWS account
- An existing S3 bucket
- AWS credentials with appropriate S3 permissions
- AWS CLI for optional command-line verification
- AWS SDK for Java 2.x configured through Maven

### Verify Java
Open Command Prompt or Terminal and run:

java -version

## 7. Project Structure
The Database Backup Utility follows a modular project structure that separates database connections, backup operations, restore operations, compression, integrity verification, storage, scheduling, configuration, command-line functionality, and exception handling.
The following structure documents the intended organization of the project:
database-backup-utility/
│
├── pom.xml
├── README.md
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── backup/
│   │   │           └── utility/
│   │   │               │
│   │   │               ├── Application.java
│   │   │               │
│   │   │               ├── backup/
│   │   │               │   ├── BackupManager.java
│   │   │               │   ├── MySqlBackup.java
│   │   │               │   ├── PostgreSqlBackup.java
│   │   │               │   ├── MongoDbBackup.java
│   │   │               │   └── SqliteBackup.java
│   │   │               │
│   │   │               ├── restore/
│   │   │               │   ├── RestoreManager.java
│   │   │               │   ├── MySqlRestore.java
│   │   │               │   ├── PostgreSqlRestore.java
│   │   │               │   ├── MongoDbRestore.java
│   │   │               │   └── SqliteRestore.java
│   │   │               │
│   │   │               ├── compression/
│   │   │               │   └── CompressionUtil.java
│   │   │               │
│   │   │               ├── storage/
│   │   │               │   ├── LocalStorage.java
│   │   │               │   └── S3Storage.java
│   │   │               │
│   │   │               ├── config/
│   │   │               │   └── DatabaseConfig.java
│   │   │               │
│   │   │               ├── scheduler/
│   │   │               │   └── BackupScheduler.java
│   │   │               │
│   │   │               ├── validation/
│   │   │               │   └── BackupValidator.java
│   │   │               │
│   │   │               └── exception/
│   │   │                   └── BackupException.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│       └── java/
│
└── target/

## 8. Supported Databases
The Database Backup Utility supports multiple database management systems.
Each database has its own connection and backup implementation.

### 8.1 MySQL
MySQL backup and restore operations use the MySQL command-line utilities:

- `mysqldump` — database backup
- `mysql` — database restore

Default MySQL configuration:
Host: localhost
Port: 3306
Username: root
Database: your_database

## 9. Configuration
The Database Backup Utility uses configuration values to define the database
connection, backup location, compression settings, and cloud storage options.

Configuration is managed by the application's configuration classes and
runtime settings.

### 9.1 Database Configuration
The application supports configuration for the following database types:

- MySQL
- PostgreSQL
- MongoDB
- SQLite

Typical database configuration values include:
Database Type
Host
Port
Database Name
Username
Password
SQLite Database Path

## 10. Database Setup
The Database Backup Utility supports the following database systems:
- MySQL
- PostgreSQL
- MongoDB
- SQLite

Before running backup or restore operations, the required database server,
database, user account, and database command-line tools must be installed
and available on the system.

### 10.1 MySQL Setup
Install MySQL Server and make sure the MySQL service is running.

Verify the MySQL client:
```cmd
mysql --version

## 11. Backup
The Database Backup Utility provides database backup functionality for
MySQL, PostgreSQL, MongoDB, and SQLite.

The backup operation is coordinated by the `BackupManager` and the
database-specific backup services.

### 11.1 Backup Components
The project contains the following backup classes:
src/main/java/com/backup/utility/backup/
├── BackupManager.java
├── BackupResult.java
├── BackupService.java
├── MySQLBackupService.java
├── PostgreSQLBackupService.java
└── MongoDBBackupService.java

## 11.2 Backup Workflow
The general backup workflow is:
Start Backup
     |
     v
Load Configuration
     |
     v
Select Database Type
     |
     v
Validate Configuration
     |
     v
Test Database Connection
     |
     v
Select Backup Service
     |
     +-------------------------------+
     |              |                |
   MySQL       PostgreSQL        MongoDB
     |              |                |
     +--------------+----------------+
                    |
                  SQLite
                    |
                    v
             Create Backup
                    |
                    v
            Check Backup Result
                    |
                    v
          Validate Backup File
                    |
                    v
              Compression
                    |
                    v
             Local Storage
                    |
                    v
              AWS S3 Upload
             (if enabled)
                    |
                    v
             Backup Completed

## 11.3 MySQL Backup
MySQL backups use the mysqldump command-line utility.

Typical command:
mysqldump -h localhost -P 3306 -u root -p your_database > backup.sql

The application executes the database backup through the Java
ProcessBuilder mechanism.

The backup process should verify:
MySQL configuration is valid
MySQL connection is available
mysqldump is installed
Backup command starts successfully
Process exit code indicates success
Backup file is created
Backup file is not unexpectedly empty

Example output file:
backup.sql

## 11.4 PostgreSQL Backup
PostgreSQL backups use pg_dump.

Typical command:
pg_dump -h localhost -p 5432 -U postgres -F c -f backup.dump your_database

The application verifies the backup process and checks the process exit
code.

Example output:
backup.dump

The PostgreSQL backup implementation is:
PostgreSQLBackupService.java

## 11.5 MongoDB Backup
MongoDB backups use the MongoDB Database Tools mongodump utility.

Typical command:
mongodump --host localhost --port 27017 --db your_database --out backup

The backup produces a MongoDB dump directory containing the database
backup files.

The application uses:
MongoDBBackupService.java

The MongoDB backup utility can be verified with:
mongodump --version

The MongoDB Database Tools version used during development was:
mngodump version: 100.18.0

## 11.6 SQLite Backup
SQLite is a file-based database.
SQLite backup does not require a database server or mysqldump,
pg_dump, or mongodump.

The project contains:
SQLiteBackupService.java
The SQLite backup operation works with the configured SQLite database
file.

Example:
Source:
C:\data\backup_test.db

Backup:
E:\DatabaseBackups\backup_test-20260827-160000.db

Before creating the backup, the application should verify that the
source database file exists and is accessible.

## 11.7 Backup Result
The project contains:
BackupResult.java
The backup result can be used to represent the outcome of a backup
operation.
A successful backup should provide enough information to determine:
Backup Status
Backup File
File Size
Database Type
Error Information (if applicable)

The application should only report a successful backup after the
backup process has completed successfully.

## 11.8 Backup Validation
After creating a backup, the application validates the generated file.
The validation should verify:
Backup Process
      |
      v
Exit Code = 0
      |
      v
Backup File Exists
      |
      v
Backup File Is Readable
      |
      v
Backup File Size > 0
      |
      v
Backup Valid

For file-based validation, Java NIO methods such as the following can
be used:
Files.exists(backupFile)
and:
Files.size(backupFile)
A zero-byte backup should normally be treated as a failed backup.

## 11.9 Backup Naming
Backup files should use a consistent timestamp-based naming convention.

Recommended timestamp format:
yyyyMMdd-HHmmss

Example:
20260827-160000

Example MySQL backup:
mysql-backup_test-20260827-160000.sql

Example PostgreSQL backup:
postgresql-backup_test-20260827-160000.dump

Example SQLite backup:
sqlite-backup_test-20260827-160000.db

MongoDB backups may be stored as a directory before compression.
The exact filename generated by the application depends on the current
implementation.

## 11.10 Backup and Compression
After a successful backup, the backup can be compressed.

Example:
backup.sql
     |
     v
GZIP Compression
     |
     v
backup.sql.gz

Compression functionality is provided by:
src/main/java/com/backup/utility/compression/
├── BackupCompressor.java
└── CompressionService.java
The compressed file should be verified after compression.

## 11.11 Local Backup Storage
After successful backup and validation, the backup can be stored locally.

Example:
E:\DatabaseBackups\

Recommended organization:
DatabaseBackups/
├── mysql/
├── postgresql/
├── mongodb/
└── sqlite/

The exact directory structure depends on the application's current
storage configuration.

## 11.12 AWS S3 Backup Storage
When S3 storage is enabled, the completed backup can be uploaded to
Amazon S3.
The storage components are:
src/main/java/com/backup/utility/storage/

├── StorageService.java
└── cloud/
    ├── CloudStorageService.java
    ├── S3StorageService.java
    └── S3StorageTest.java

The backup flow becomes:
Database
   |
   v
Backup
   |
   v
Validation
   |
   v
Compression
   |
   v
Local Storage
   |
   v
S3StorageService
   |
   v
Amazon S3
S3 upload should only be reported as successful after the upload
operation completes successfully.

## 11.13 Backup Error Handling
The backup operation should handle errors such as:
Invalid database configuration
Database connection failure
Authentication failure
Database does not exist
Required backup utility not found
Backup process failure
Permission denied
Backup directory unavailable
Backup file not created
Zero-byte backup file
Compression failure
S3 upload failure

The application should provide a meaningful error message instead of
reporting a successful backup when an operation fails.

## 11.14 Backup Success Criteria
A backup should be considered successful only when the required stages
have completed successfully.

Database Connection
        +
Backup Process
        +
Exit Code = 0
        +
Backup File Exists
        +
Backup File Valid
        +
Compression Successful (if enabled)
        +
Local Storage Successful
        +
S3 Upload Successful (if enabled)
        =
BACKUP SUCCESSFUL

## 11.15 Manual Database Utility Verification
Before testing the Java application, the required external utilities
can be checked from Windows CMD.

MySQL:
where mysqldump
mysqldump --version

PostgreSQL:
where pg_dump
pg_dump --version

where pg_restore
pg_restore --version

MongoDB:
where mongodump
mongodump --version

where mongorestore
mongorestore --version

SQLite:
Verify that the configured SQLite database file exists.

## 11.16 Backup Testing
A complete backup test should follow this sequence:
1. Start the required database server
2. Verify database connection
3. Verify the required backup utility
4. Start the Java application
5. Select/configure the database
6. Execute backup
7. Check the backup result
8. Verify the generated file
9. Check file size
10. Compress the backup if enabled
11. Verify local storage
12. Verify S3 upload if enabled
13. Record the result

Expected successful result:
Backup completed successfully.

The exact console message depends on the current implementation of
Application.java.

## 11.17 Backup Implementation Summary
Database	Backup Method	Java Implementation
MySQL	mysqldump	MySQLBackupService.java
PostgreSQL	pg_dump	PostgreSQLBackupService.java
MongoDB	mongodump	MongoDBBackupService.java
SQLite	Database file backup	SQLiteBackupService.java

## 12. Restore
The Database Backup Utility provides restore functionality for the supported
database systems. Restore operations use the database-specific restore
services shown in the project structure.

### 12.1 Restore Components
The project contains restore implementations for:

- MySQL — `RestoreService.java`
- PostgreSQL — `PostgreSQLRestoreService.java`
- MongoDB — `MongoDBRestoreService.java`
- SQLite — `SQLiteRestoreService.java`

### 12.2 Restore Workflow
The general restore workflow is:
Start Restore
     |
     v
Load Configuration
     |
     v
Validate Backup File
     |
     v
Select Database Type
     |
     v
Select Restore Service
     |
     v
Execute Restore
     |
     v
Check Restore Result
     |
     v
Restore Completed
Restore should only be reported as successful when the restore operation
completes successfully.

## 12.3. MongoDB Backup
The Database Backup Utility supports MongoDB database backups using the
MongoDB Database Tools.

The application uses:
- `mongodump` for creating MongoDB backups
- `mongorestore` for restoring MongoDB backups

### 12.4 MongoDB Requirements
MongoDB Database Tools must be installed and available in the system PATH.

Verify the installation using:
```cmd
mongodump --version

## 13. Compression
The Database Backup Utility provides backup compression functionality using GZIP compression.
Compression is used to reduce the size of backup files and save local or cloud storage space.

### 13.1 Compression Component
The compression functionality is implemented in:
src/main/java/com/backup/utility/compression/
└── CompressionUtil.java

### 13.2 Compression Workflow
The general compression workflow is:
Backup File
     |
     v
Validate Backup
     |
     v
GZIP Compression
     |
     v
Compressed Backup
     |
     v
Verify Compressed File

### 13.3 GZIP Compression
The application can compress a completed backup file using GZIP.
Example:
Before Compression:
backup.sql

        |
        v
GZIP Compression

        |
        v
After Compression:
backup.sql.gz

For example:
mysql-backup_test-20260827-160000.sql
can be compressed to:
mysql-backup_test-20260827-160000.sql.gz

### 13.4 Compression Validation
After compression, the application should verify that the compressed file:
* Exists
* Is readable
* Is not empty
* Was created successfully
A compression operation should not be reported as successful if the compressed file was not created correctly.

### 13.5 Compression Error Handling
The compression functionality should handle errors such as:
* Source backup file does not exist
* Source backup file cannot be read
* Compression operation fails
* Destination directory is unavailable
* Compressed file cannot be created
* Compressed file is empty or invalid
The application should provide a clear error message when compression fails.

### 13.6 Compression and Backup Workflow
When compression is enabled, the complete workflow is:
Database
   |
   v
Create Backup
   |
   v
Validate Backup
   |
   v
GZIP Compression
   |
   v
Validate Compressed File
   |
   v
Local Storage
   |
   v
S3 Upload (if enabled)
Compression is performed only after the database backup has been created successfully and passed the required backup validation checks.

### 13.7 Compression Summary
| Component              | Purpose                                   |
| ---------------------- | ----------------------------------------- |
| `CompressionUtil.java` | Provides backup compression functionality |
| GZIP                   | Compresses backup files                   |
| `.gz`                  | Compressed backup file extension          |
| Validation             | Verifies the compressed file              |


## 14. Local Storage
The Database Backup Utility provides local storage functionality for storing database backup files on the local system.
Local storage allows backup files to be retained on the computer before they are optionally uploaded to Amazon S3.

### 14.1 Local Storage Component
The local storage functionality is implemented in:
src/main/java/com/backup/utility/storage/
├── LocalStorage.java
└── S3Storage.java
The `LocalStorage.java` class is responsible for handling backup files stored on the local file system.

### 14.2 Local Storage Workflow
The general local storage workflow is:
Database Backup
      |
      v
Backup Validation
      |
      v
Compression (if enabled)
      |
      v
LocalStorage
      |
      v
Local Backup Directory
      |
      v
Backup Stored Successfully

### 14.3 Local Backup Directory
Backup files are stored in a local backup directory configured by the application.
Example:
E:\DatabaseBackups\
A recommended organization is:
DatabaseBackups/
├── mysql/
├── postgresql/
├── mongodb/
└── sqlite/
The actual directory used by the application depends on its current configuration.

### 14.4 Backup File Storage
After a backup has been successfully created and validated, the application stores the backup file in the configured local storage location.

Example:
E:\DatabaseBackups\mysql\
└── mysql-backup_test-20260827-160000.sql

For compressed backups:
E:\DatabaseBackups\mysql\
└── mysql-backup_test-20260827-160000.sql.gz


### 14.5 Local Storage Validation
Before storing a backup, the application should verify that:
* The backup file exists
* The backup file is readable
* The backup file is not empty
* The destination directory exists or can be created
* The application has permission to write to the destination
* The backup file is stored successfully
A local storage operation should only be reported as successful after the backup has been successfully written to the destination.

### 14.6 Local Storage Error Handling
The application should handle local storage errors such as:
* Backup file does not exist
* Backup file cannot be read
* Destination directory does not exist
* Destination directory cannot be created
* Permission denied
* Insufficient storage space
* File copy or write operation failure
* Invalid backup destination
The application should display a meaningful error message when local storage fails.

### 14.7 Local Storage and S3
Local storage can be used together with Amazon S3 storage.

The complete storage workflow is:
Backup
   |
   v
Validation
   |
   v
Compression (if enabled)
   |
   v
LocalStorage
   |
   v
Local Backup
   |
   v
S3Storage (if enabled)
   |
   v
Amazon S3
This allows the application to maintain a local copy of the backup while also storing a copy in Amazon S3.

### 14.8 Local Storage Summary
| Component                    | Purpose                                                |
| ---------------------------- | ------------------------------------------------------ |
| `LocalStorage.java`          | Stores backup files on the local file system           |
| Local Backup Directory       | Location where backup files are retained               |
| File Validation              | Verifies backup files before storage                   |
| Local Storage Error Handling | Handles file and directory storage failures            |
| S3 Integration               | Optionally uploads locally stored backups to Amazon S3 |


## 15. AWS S3 Storage
The Database Backup Utility supports Amazon S3 cloud storage for storing database backup files.
Amazon S3 provides remote cloud storage for backups and can be used together with the application's local storage functionality.

### 15.1 S3 Storage Components
The S3 storage functionality is implemented in:
src/main/java/com/backup/utility/storage/
├── LocalStorage.java
└── S3Storage.java
The `S3Storage.java` class is responsible for uploading backup files to Amazon S3.

### 15.2 AWS Requirements
To use Amazon S3 storage, the following are required:
* An AWS account
* An existing Amazon S3 bucket
* AWS credentials with appropriate S3 permissions
* AWS SDK for Java 2.x
* Network access to Amazon S3
AWS credentials should be provided through supported external credential providers and should not be hard-coded in the source code.

### 15.3 S3 Storage Configuration
The application requires the information necessary to identify the S3 storage location.
Typical configuration includes:
AWS Region
S3 Bucket Name
S3 Object Key / Backup Path
AWS Credentials
The actual configuration depends on the application's current implementation.

### 15.4 S3 Upload Workflow
When S3 storage is enabled, the backup workflow is:
Database
   |
   v
Create Backup
   |
   v
Validate Backup
   |
   v
Compression (if enabled)
   |
   v
Local Storage
   |
   v
S3Storage
   |
   v
Amazon S3
   |
   v
Upload Successful
The application should only report the S3 upload as successful after Amazon S3 confirms that the upload operation has completed successfully.

### 15.5 S3 Backup Organization
Backups can be organized in the S3 bucket using object keys.
Example:
S3 Bucket
│
├── mysql/
│   └── mysql-backup_test-20260827-160000.sql.gz
│
├── postgresql/
│   └── postgresql-backup_test-20260827-160000.dump.gz
│
├── mongodb/
│   └── mongodb-backup_test-20260827-160000.gz
│
└── sqlite/
    └── sqlite-backup_test-20260827-160000.db.gz
The exact S3 object-key structure depends on the application's configuration.

### 15.6 S3 Upload Validation
After uploading a backup, the application should verify that the upload operation completed successfully.
The validation process includes:
Backup File
     |
     v
File Exists
     |
     v
File Valid
     |
     v
S3 Upload
     |
     v
Upload Completed
     |
     v
S3 Backup Stored
A failed upload should not be reported as a successful cloud backup.

### 15.7 S3 Error Handling
The application should handle S3-related errors such as:
* Invalid AWS credentials
* Missing S3 bucket
* Incorrect AWS region
* Insufficient S3 permissions
* Network or connectivity failure
* Upload failure
* Invalid backup file
* S3 service errors
The application should display a meaningful error message when an S3 operation fails.

### 15.8 Security
AWS credentials must not be hard-coded in Java source files.
The application should use supported AWS credential providers.

Sensitive information such as:
* AWS access keys
* AWS secret keys
* Database passwords
should not be committed to GitHub or printed in application logs.

### 15.9 Local Storage and S3 Storage
The application can use local storage and S3 storage together.

                 Backup
                    |
                    v
                Validation
                    |
                    v
          Compression (optional)
                    |
              +-----+-----+
              |           |
              v           v
        LocalStorage   S3Storage
              |           |
              v           v
       Local Backup   Amazon S3
This provides both a local backup copy and an optional cloud backup copy.

### 15.10 S3 Storage Summary
| Component               | Purpose                                      |
| ----------------------- | -------------------------------------------- |
| `S3Storage.java`        | Handles Amazon S3 backup storage             |
| AWS SDK for Java 2.x    | Provides AWS S3 integration                  |
| S3 Bucket               | Stores backup files in the cloud             |
| AWS Region              | Identifies the S3 storage region             |
| S3 Object Key           | Identifies the backup location/name          |
| AWS Credential Provider | Provides AWS authentication securely         |
| Error Handling          | Handles S3 upload and cloud-storage failures |


## 16. Scheduling
The Database Backup Utility provides scheduling functionality for automating database backup operations.
The scheduling component allows backup operations to be executed automatically according to a configured schedule instead of requiring the user to start every backup manually.

### 16.1 Scheduling Component
The scheduling functionality is implemented in:
src/main/java/com/backup/utility/scheduler/
└── BackupScheduler.java
The `BackupScheduler.java` class is responsible for managing scheduled backup operations.

### 16.2 Scheduling Workflow
The general scheduling workflow is:
Configure Backup Schedule
          |
          v
     BackupScheduler
          |
          v
   Wait Until Scheduled Time
          |
          v
     Start Backup
          |
          v
   Validate Backup
          |
          v
 Compression (if enabled)
          |
          v
    Local Storage
          |
          v
 S3 Storage (if enabled)
          |
          v
   Backup Completed


### 16.3 Scheduled Backup
A scheduled backup can automatically start the backup process at the configured time or interval.
The scheduled operation follows the same backup workflow as a manually triggered backup:

Scheduled Trigger
      |
      v
Load Configuration
      |
      v
Test Database Connection
      |
      v
Create Database Backup
      |
      v
Validate Backup
      |
      v
Compress Backup (if enabled)
      |
      v
Store Backup Locally
      |
      v
Upload to S3 (if enabled)


### 16.4 Scheduling Configuration
The scheduling functionality may require configuration values such as:
Schedule
Backup Time
Backup Interval
Database Type
Backup Location
Compression Setting
S3 Storage Setting
The exact scheduling options depend on the current implementation of `BackupScheduler.java`.

### 16.5 Scheduled Backup Error Handling
The scheduler should handle failures that occur during an automated backup operation, including:
* Database connection failure
* Invalid database configuration
* Backup command failure
* Backup validation failure
* Compression failure
* Local storage failure
* S3 upload failure
A failed scheduled backup should not be reported as successful.

### 16.6 Scheduling and Logging
Scheduled backup operations should provide clear status information so that the user can determine whether the scheduled backup:
* Started successfully
* Completed successfully
* Failed
* Encountered a database error
* Encountered a storage or compression error

### 16.7 Scheduling Summary
| Component              | Purpose                                              |
| ---------------------- | ---------------------------------------------------- |
| `BackupScheduler.java` | Manages automated backup operations                  |
| Schedule Configuration | Defines when backups should run                      |
| Backup Process         | Creates the scheduled database backup                |
| Validation             | Verifies the generated backup                        |
| Compression            | Optionally compresses the backup                     |
| Local Storage          | Stores the scheduled backup locally                  |
| S3 Storage             | Optionally uploads the scheduled backup to Amazon S3 |
| Error Handling         | Handles failures during scheduled operations         |

## 17. CLI Usage
The Database Backup Utility provides a command-line interface (CLI) for performing database backup, restore, compression, validation, and storage operations.

The main application entry point is:
src/main/java/com/backup/utility/Application.java
The application can be started from the command line using Java or the generated Maven JAR file.

### 17.1 Display Help
To display the available command-line options:
java -jar target\database-backup-utility-1.0.0.jar --help
The help option displays information about the available commands and their usage.

### 17.2 Database Connection Testing
The application provides functionality to test database connectivity before performing backup or restore operations.
The connection test verifies whether the configured database can be reached using the supplied configuration.

Typical operations include:
Test MySQL Connection
Test PostgreSQL Connection
Test MongoDB Connection
Test SQLite Connection

### 17.3 Backup Operation
The CLI can be used to start a database backup.

The general workflow is:
CLI Command
     |
     v
Load Configuration
     |
     v
Select Database
     |
     v
Test Connection
     |
     v
Create Backup
     |
     v
Validate Backup
     |
     v
Compress (if enabled)
     |
     v
Local Storage
     |
     v
S3 Storage (if enabled)

Example command format:
java -jar target\database-backup-utility-1.0.0.jar backup
The exact command-line options depend on the current implementation of `Application.java`.

### 17.4 Restore Operation
The CLI can also be used to restore a database from an existing backup file.
General workflow:
CLI Command
     |
     v
Select Database
     |
     v
Select Backup File
     |
     v
Validate Backup
     |
     v
Restore Database
     |
     v
Verify Restore

Example command format:
java -jar target\database-backup-utility-1.0.0.jar restore
The exact restore options depend on the current implementation.

### 17.5 Backup File Validation
The CLI can perform backup validation before storage or restore operations.
Validation checks may include:
Backup File Exists
       |
       v
File Is Readable
       |
       v
File Size > 0
       |
       v
Backup File Valid


### 17.6 Compression
When compression is enabled, the CLI can compress a successfully created backup.
Example:
backup.sql
    |
    v
GZIP Compression
    |
    v
backup.sql.gz

### 17.7 Local Storage
The CLI can store completed backup files in the configured local backup directory.

Example:
E:\DatabaseBackups\
The backup is stored locally after successful backup and validation.

### 17.8 AWS S3 Storage
When S3 storage is enabled, the CLI can upload the completed backup to Amazon S3.
General workflow:
Backup
   |
   v
Validation
   |
   v
Compression
   |
   v
Local Storage
   |
   v
S3 Upload
The application should report the S3 operation as successful only after the upload has completed successfully.

### 17.9 CLI Error Handling
The CLI should provide meaningful error messages when an operation fails.
Possible errors include:
* Invalid command
* Invalid database configuration
* Database connection failure
* Required database utility not found
* Backup failure
* Restore failure
* Invalid backup file
* Compression failure
* Local storage failure
* S3 upload failure
The application should not report an operation as successful when an error occurs.

### 17.10 CLI Operation Summary
| Operation                | Purpose                          |
| ------------------------ | -------------------------------- |
| `--help`                 | Display available CLI options    |
| Database connection test | Verify database connectivity     |
| Backup                   | Create a database backup         |
| Restore                  | Restore a database from a backup |
| Validation               | Verify backup file validity      |
| Compression              | Compress backup files            |
| Local Storage            | Store backups locally            |
| S3 Storage               | Upload backups to Amazon S3      |

### 17.11 CLI Entry Point
All command-line operations are handled through the main application class:
src/main/java/com/backup/utility/Application.java
The CLI provides a single entry point for managing the database backup utility and its supported operations.

## 18. Error Handling
The Database Backup Utility provides error handling to prevent database, file, process, compression, storage, and configuration failures from being reported as successful operations.
The application uses a dedicated exception component to handle backup-related errors.

### 18.1 Error Handling Component
The exception functionality is implemented in:
src/main/java/com/backup/utility/exception/

└── BackupException.java
`BackupException.java` is used to represent errors that occur during backup-related operations.

### 18.2 Error Handling Workflow
The general error-handling workflow is:
Start Operation
      |
      v
Validate Configuration
      |
      v
Test Database Connection
      |
      v
Execute Operation
      |
      +--------------------+
      |                    |
    Success              Failure
      |                    |
      v                    v
Continue              Handle Error
      |                    |
      v                    v
Next Step          BackupException
      |                    |
      v                    v
Operation Complete   Display Error


### 18.3 Database Errors
The application should handle database-related errors such as:
* Invalid database configuration
* Database connection failure
* Authentication failure
* Database does not exist
* Database server unavailable
* Invalid database credentials
* Database operation failure
The application should provide a meaningful error message instead of reporting the operation as successful.

### 18.4 External Utility Errors
MySQL, PostgreSQL, and MongoDB backup and restore operations depend on external command-line utilities.

The application should handle errors such as:
* Required utility not installed
* Utility not available in the system PATH
* Invalid command
* Invalid command arguments
* Process execution failure
* Non-zero process exit code
* External utility failure

Examples of required utilities include:
MySQL:
mysqldump
mysql

PostgreSQL:
pg_dump
pg_restore
psql

MongoDB:
mongodump
mongorestore

### 18.5 File and Directory Errors
The application should handle file-system errors such as:
* Backup file does not exist
* Backup file cannot be read
* Backup file cannot be created
* Backup file is empty
* Backup directory does not exist
* Backup directory cannot be created
* Permission denied
* File copy failure
* Insufficient storage space
File validation should be performed before important operations such as restore, compression, and storage.

### 18.6 Compression Errors
Compression operations should handle errors such as:
* Source file does not exist
* Source file cannot be read
* GZIP compression failure
* Destination file cannot be created
* Compressed file is empty
* Compressed file validation failure
A compression operation should only be reported as successful after the compressed file has been created and validated.

### 18.7 Local Storage Errors
Local storage operations should handle:
* Invalid destination path
* Destination directory unavailable
* Permission errors
* File write failure
* File copy failure
* Insufficient disk space
The application should not report successful local storage when the backup was not successfully stored.

### 18.8 AWS S3 Errors
When Amazon S3 storage is enabled, the application should handle:
* Invalid AWS credentials
* Missing S3 bucket
* Incorrect AWS region
* Insufficient S3 permissions
* Network failure
* S3 upload failure
* AWS service errors
The S3 upload should only be reported as successful after the upload operation has completed successfully.

### 18.9 Configuration Errors
The application should validate required configuration values before starting an operation.

Possible configuration errors include:
Missing Database Type
Missing Database Host
Invalid Database Port
Missing Database Name
Missing Username
Invalid Database Path
Invalid Backup Directory
Invalid S3 Configuration
Invalid configuration should stop the operation before attempting the backup or restore.

### 18.10 Backup Failure Criteria
A backup should be considered failed when any required operation fails.
Database Connection
        |
        v
Backup Process
        |
        v
Exit Code
        |
        v
Backup File
        |
        v
Backup Validation
        |
        v
Compression (if enabled)
        |
        v
Local Storage
        |
        v
S3 Upload (if enabled)
If a required stage fails, the application should report the backup as failed.

### 18.11 Error Messages
Error messages should be clear enough for the user to understand what went wrong.

Example:
Backup failed: MySQL connection could not be established.

Another example:
Backup failed: mysqldump process returned a non-zero exit code.

For S3:
S3 upload failed: Unable to store backup in Amazon S3.
Sensitive information such as database passwords and AWS secret keys should not be included in error messages or logs.

### 18.12 Error Handling Summary
| Error Category   | Examples                                   |
| ---------------- | ------------------------------------------ |
| Database         | Connection failure, authentication failure |
| External Utility | Utility missing, command failure           |
| File System      | File missing, permission denied            |
| Validation       | Empty or invalid backup                    |
| Compression      | GZIP compression failure                   |
| Local Storage    | Write or copy failure                      |
| AWS S3           | Authentication, permission, upload failure |
| Configuration    | Missing or invalid configuration           |
| Process          | Non-zero exit code, execution failure      |

### 18.13 Error Handling Objective

The primary objective of error handling is to ensure that:
Operation Succeeds
       |
       v
Report SUCCESS

and:
Operation Fails
       |
       v
Handle Error
       |
       v
Report FAILURE
The application should never report a backup or restore operation as successful when a required operation has failed.

## 19. Logging
The Database Backup Utility provides logging and operation status messages to help monitor database backup, restore, compression, validation, scheduling, and storage operations.
Logging helps users identify whether an operation completed successfully or failed and provides information that can assist with troubleshooting.

### 19.1 Logging Objectives
The logging functionality is intended to:
* Report the start of an operation
* Report successful operations
* Report failed operations
* Provide useful error information
* Help identify backup and restore failures
* Assist with troubleshooting
* Provide clear operation status messages

### 19.2 Operations That Should Be Logged
The application can provide status information for the following operations:
Database Connection
Backup
Restore
Backup Validation
Compression
Local Storage
AWS S3 Storage
Scheduling
Error Handling

### 19.3 Backup Logging
During a backup operation, useful status messages include:
Backup started
Database connection successful
Backup process started
Backup file created
Backup validation successful
Compression completed (if enabled)
Local storage completed
S3 upload completed (if enabled)
Backup completed successfully

If a backup fails, the application should provide a clear failure message.
Example:
Backup failed: Unable to create database backup.


### 19.4 Restore Logging
During a restore operation, status information may include:
Restore started
Backup file validation started
Backup file validation successful
Database restore started
Database restore completed successfully
If the restore fails, the application should report the failure clearly.

Example:
Restore failed: Unable to restore the database from the backup file.

### 19.5 Compression Logging
Compression operations should provide status information such as:
Compression started
Backup file compressed successfully
Compressed file validation successful
Compression completed

If compression fails:
Compression failed: Unable to create the compressed backup file.

### 19.6 Local Storage Logging
Local storage operations may report:
Local backup storage started
Backup file stored successfully
Local storage completed

If local storage fails:
Local storage failed: Unable to store the backup file.

### 19.7 AWS S3 Logging
When S3 storage is enabled, useful status messages include:
S3 upload started
Backup uploaded successfully
S3 upload completed

If the upload fails:
S3 upload failed: Unable to upload the backup to Amazon S3.

### 19.8 Scheduled Backup Logging
For scheduled operations, status information may include:
Scheduled backup started
Database backup started
Scheduled backup completed successfully

If a scheduled backup fails:
Scheduled backup failed: Backup operation was not completed.

### 19.9 Error Logging
Errors should provide enough information to identify the failed operation.
Examples include:
Database connection failed
Backup process failed
Backup validation failed
Compression failed
Local storage failed
S3 upload failed
Restore failed
Error messages should not expose sensitive information.

The following information should never be written to logs:
Database Password
AWS Secret Access Key
Other Sensitive Credentials


### 19.10 Logging Levels
Where supported by the application's logging implementation, messages can be categorized by severity:
| Level | Purpose                                        |
| ----- | ---------------------------------------------- |
| INFO  | Normal application and operation status        |
| WARN  | Potential or non-critical problems             |
| ERROR | Operation failures and exceptions              |
| DEBUG | Detailed information useful during development |
The exact logging framework and configuration depend on the current implementation of the project.

### 19.11 Example Operation Log
A successful backup may produce status messages similar to:
[INFO] Backup operation started
[INFO] Database connection successful
[INFO] Backup file created successfully
[INFO] Backup validation successful
[INFO] Compression completed
[INFO] Local backup stored successfully
[INFO] S3 upload completed successfully
[INFO] Backup operation completed successfully

A failed operation may produce:
[INFO] Backup operation started
[INFO] Database connection successful
[ERROR] Backup process failed
[ERROR] Backup operation failed

### 19.12 Logging and Security
Logging must not expose credentials or other sensitive information.
Logs should contain operational information rather than secret values.

For example, this is acceptable:
S3 upload failed for backup file.

The application should not log:
AWS Secret Access Key
Database Password


### 19.13 Logging Summary
| Operation           | Logging Purpose                   |
| ------------------- | --------------------------------- |
| Database Connection | Report connection status          |
| Backup              | Track backup progress and result  |
| Restore             | Track restore progress and result |
| Validation          | Report validation status          |
| Compression         | Report compression status         |
| Local Storage       | Report local storage status       |
| S3 Storage          | Report cloud upload status        |
| Scheduling          | Track scheduled backup execution  |
| Errors              | Identify operation failures       |

### 19.14 Logging Objective
The main objective of logging is to provide clear and useful operational information without exposing sensitive credentials.
Operation
    |
    v
Status Message
    |
    +----> SUCCESS
    |
    +----> FAILURE
             |
             v
        Error Information
Logging allows users to understand what the application is doing and helps identify problems when backup or restore operations fail.

## 20. Security
The Database Backup Utility is designed to protect database credentials, AWS credentials, backup data, and other sensitive information during backup and restore operations.
Security is applied through secure configuration management, credential protection, input validation, error handling, and safe logging practices.

### 20.1 Security Objectives
The main security objectives are:
* Protect database credentials
* Protect AWS credentials
* Prevent sensitive information from being stored in source code
* Prevent credentials from being committed to GitHub
* Prevent passwords and secret keys from appearing in application logs
* Validate configuration before database operations
* Handle authentication and authorization failures safely
* Protect backup files from unauthorized access

### 20.2 Database Credential Security
Database usernames and passwords should not be hard-coded in Java source files.
Database configuration should be provided through external configuration or runtime settings.

Typical configuration values include:
Database Type
Database Host
Database Port
Database Name
Database Username
Database Password
SQLite Database Path
Sensitive values such as database passwords should not be displayed in console output or logs.

### 20.3 AWS Credential Security
AWS credentials must not be hard-coded in the application source code.
The application should use supported AWS credential providers to obtain AWS credentials securely.

The following information should never be committed to GitHub:
AWS Access Key ID
AWS Secret Access Key
AWS Session Token
Database Passwords
Other Secret Credentials


### 20.4 GitHub Security
Sensitive configuration files and credential information should be excluded from version control when appropriate.
The project should use `.gitignore` to prevent sensitive or generated files from being committed.
Examples of files or information that may require exclusion include:
.env
*.secret
*.key
Local configuration files
Database credential files
Backup files
Generated build files
Actual exclusions should match the project's configuration and security requirements.

### 20.5 Backup File Security
Database backups may contain sensitive or confidential database information.
Backup files should therefore be stored in a protected location with appropriate file-system permissions.
Access to backup directories should be limited to authorized users.

Example:
Database
    |
    v
Backup File
    |
    v
Protected Local Storage
    |
    +----> Optional Compression
    |
    +----> Optional Amazon S3 Storage

### 20.6 S3 Storage Security
When backups are uploaded to Amazon S3, the S3 bucket and IAM permissions should be configured according to the principle of least privilege.
The application should use only the permissions required for its S3 operations.
For example, if the application only needs to upload backups, it should not be given unnecessary administrative permissions.

### 20.7 Sensitive Information in Logs
Application logs should not expose sensitive credentials.

The following information must not be logged:
Database Password
AWS Secret Access Key
AWS Session Token
Other Authentication Secrets
Safe operational messages can identify the operation without exposing credentials.

Example:
S3 upload completed successfully.
Instead of displaying credential values.

### 20.8 Input and Configuration Validation
The application should validate configuration values before performing database operations.
Validation should help prevent invalid or unsafe configuration from reaching database backup, restore, compression, or storage operations.

Examples include:
Validate Database Type
Validate Database Host
Validate Database Port
Validate Database Name
Validate Backup Path
Validate SQLite Database Path
Validate S3 Configuration

### 20.9 External Command Security
MySQL, PostgreSQL, and MongoDB operations use external database command-line utilities.
The application should construct command arguments carefully when using `ProcessBuilder`.

External command execution should:
* Use separate command arguments
* Validate configuration values
* Avoid exposing passwords in command output
* Check the process exit code
* Handle process failures safely

Required utilities include:
MySQL:
mysqldump
mysql

PostgreSQL:
pg_dump
pg_restore
psql

MongoDB:
mongodump
mongorestore


### 20.10 Error Handling and Security
Error messages should provide enough information to troubleshoot failures without exposing sensitive information.

For example:
Backup failed: Database connection could not be established.
is preferable to displaying a database password or secret credential.

### 20.11 Security During Restore
Restore operations can modify or overwrite database data.

Before performing a restore, the application should:
* Validate the backup file
* Verify that the backup file exists
* Verify that the backup file is readable
* Ensure the selected database configuration is valid
* Report restore failures clearly

Only a valid backup should be passed to the restore operation.

### 20.12 Security Summary
| Security Area        | Protection                                      |
| -------------------- | ----------------------------------------------- |
| Database Credentials | Kept outside source code                        |
| AWS Credentials      | Obtained through supported credential providers |
| GitHub               | Secrets should not be committed                 |
| Backup Files         | Stored in protected locations                   |
| S3                   | Use appropriate bucket and IAM permissions      |
| Logs                 | Do not expose passwords or secret keys          |
| Configuration        | Validate before operations                      |
| External Commands    | Safely construct and execute commands           |
| Restore              | Validate backup before restoration              |
| Error Messages       | Avoid exposing sensitive information            |


### 20.13 Security Objective
The overall security workflow is:
Protect Credentials
        |
        v
Validate Configuration
        |
        v
Secure Database Operations
        |
        v
Protect Backup Files
        |
        v
Secure Cloud Storage
        |
        v
Protect Logs and Error Messages
```

The security design aims to ensure that database and AWS credentials remain protected while backup, restore, compression, local storage, scheduling, and Amazon S3 operations are performed.

## 21. Testing
The Database Backup Utility includes testing to verify the correctness, reliability, and behavior of database backup, restore, compression, validation, storage, and configuration functionality.
Testing helps ensure that successful operations are correctly reported and that failures are handled appropriately.

### 21.1 Testing Technologies
The project uses the following testing technologies:
| Technology | Purpose                      |
| ---------- | ---------------------------- |
| JUnit 5    | Unit and integration testing |
| Mockito    | Mock-based testing           |
| Maven      | Build and test execution     |

### 21.2 Testing Areas
The application can be tested across the following areas:
Database Connection
        |
        v
Backup
        |
        v
Restore
        |
        v
Backup Validation
        |
        v
Compression
        |
        v
Local Storage
        |
        v
AWS S3 Storage
        |
        v
Scheduling
        |
        v
Error Handling

### 21.3 Database Connection Testing
Database connection testing verifies that the application can connect to the configured database.

The following database types should be tested:
MySQL
PostgreSQL
MongoDB
SQLite

A successful connection test should confirm that the configured database is accessible.
A failed connection should produce a clear error message.

### 21.4 Backup Testing
Backup testing verifies that the application can create valid database backups.

The backup test should verify:
* Database connection
* Required backup utility availability
* Backup process execution
* Process exit code
* Backup file creation
* Backup file readability
* Backup file size
* Backup validation

Example successful result:
Backup completed successfully.

### 21.5 Restore Testing
Restore testing verifies that a previously created backup can be restored successfully.

The restore test should verify:
* Backup file exists
* Backup file is readable
* Backup file passes validation
* Database configuration is valid
* Restore process starts successfully
* Restore process completes successfully
* Restore errors are handled correctly

### 21.6 Compression Testing
Compression testing verifies that backup files can be compressed using GZIP.

The test should verify:
Original Backup
      |
      v
GZIP Compression
      |
      v
Compressed Backup
      |
      v
Compressed File Validation
The compressed file should exist and should not be unexpectedly empty.

### 21.7 Backup Validation Testing
Backup validation testing verifies that invalid backup files are detected.

Examples include:
Valid backup file       -> PASS
Missing backup file     -> FAIL
Empty backup file       -> FAIL
Unreadable backup file  -> FAIL

The validation functionality should prevent invalid backup files from being treated as successful backups.

### 21.8 Local Storage Testing
Local storage testing verifies that backup files can be stored in the configured local backup directory.

The test should verify:
* Destination directory
* File creation or copying
* File existence
* File accessibility
* Storage failure handling

Example:
Backup File
    |
    v
LocalStorage
    |
    v
Destination Directory
    |
    v
Stored Successfully

### 21.9 AWS S3 Testing
S3 testing verifies that backup files can be uploaded to Amazon S3 when cloud storage is enabled.

The test should verify:
* AWS configuration
* S3 bucket configuration
* Authentication
* Upload operation
* Upload failure handling
S3 integration tests may require a valid AWS environment and appropriate permissions.

### 21.10 Mock Testing with Mockito
Mockito can be used to isolate components during unit testing.
Mock-based testing can be used for components such as:
BackupManager
RestoreManager
LocalStorage
S3Storage
BackupValidator
BackupScheduler
Mockito allows external dependencies to be simulated without requiring every test to access a real database or AWS environment.

### 21.11 Integration Testing
Integration testing verifies that multiple components work together correctly.

Examples include:
Database
   |
   v
Backup
   |
   v
Validation
   |
   v
Compression
   |
   v
Local Storage
   |
   v
S3 Storage
Integration testing can use actual database installations and configured cloud storage where required.

### 21.12 External Utility Testing
The application depends on external database command-line utilities.
These should be verified before performing integration tests.

MySQL:
```cmd
where mysqldump
mysqldump --version
where mysql
mysql --version

PostgreSQL:
```cmd
where pg_dump
pg_dump --version
where pg_restore
pg_restore --version
where psql
psql --version

MongoDB:
```cmd
where mongodump
mongodump --version
where mongorestore
mongorestore --version

SQLite:
Verify that the configured SQLite database file exists and is accessible.

### 21.13 Maven Test Execution
Tests can be executed using Maven.
From the project root directory:
```cmd
mvn test

Maven compiles the project and executes the configured test cases.
A successful test execution should complete without test failures.

### 21.14 Test Result
Testing results should clearly indicate whether each test passed or failed.

Example:
Database Connection Test       PASS
Backup Test                    PASS
Restore Test                   PASS
Compression Test               PASS
Validation Test                PASS
Local Storage Test             PASS
S3 Storage Test                PASS
Error Handling Test            PASS

If a test fails, the failure should be investigated before the feature is considered successfully tested.

### 21.15 Testing Objective
The main objective of testing is to verify that the Database Backup Utility:
* Creates reliable backups
* Restores valid backups
* Detects invalid backup files
* Compresses backups correctly
* Stores backups locally
* Uploads backups to S3 when enabled
* Handles failures correctly
* Provides clear operation status
* Protects sensitive configuration information

## 22. Test Cases
The following test cases are used to verify the functionality, reliability, error handling, storage, compression, and restore operations of the Database Backup Utility.

### 22.1 Test Case Format
Each test case contains:
* Test Case ID
* Test Description
* Preconditions
* Test Steps
* Expected Result
* Status

### 22.2 Database Connection Test Cases
| Test Case ID | Test Description                                    | Preconditions                                          | Expected Result                             | Status |
| ------------ | --------------------------------------------------- | ------------------------------------------------------ | ------------------------------------------- | ------ |
| TC-DB-001    | Test MySQL connection with valid configuration      | MySQL server is running and credentials are valid      | MySQL connection succeeds                   | PASS   |
| TC-DB-002    | Test PostgreSQL connection with valid configuration | PostgreSQL server is running and credentials are valid | PostgreSQL connection succeeds              | PASS   |
| TC-DB-003    | Test MongoDB connection with valid configuration    | MongoDB is running and configuration is valid          | MongoDB connection succeeds                 | PASS   |
| TC-DB-004    | Test SQLite connection with valid database file     | SQLite database file exists                            | SQLite connection succeeds                  | PASS   |
| TC-DB-005    | Test connection with invalid configuration          | Invalid database configuration is provided             | Connection fails with a clear error message | PASS   |

### 22.3 Backup Test Cases
| Test Case ID | Test Description                      | Preconditions                                      | Expected Result                                | Status |
| ------------ | ------------------------------------- | -------------------------------------------------- | ---------------------------------------------- | ------ |
| TC-BKP-001   | Create MySQL backup                   | MySQL is available and `mysqldump` is installed    | MySQL backup file is created successfully      | PASS   |
| TC-BKP-002   | Create PostgreSQL backup              | PostgreSQL is available and `pg_dump` is installed | PostgreSQL backup file is created successfully | PASS   |
| TC-BKP-003   | Create MongoDB backup                 | MongoDB is available and `mongodump` is installed  | MongoDB backup is created successfully         | PASS   |
| TC-BKP-004   | Create SQLite backup                  | SQLite database file exists and is accessible      | SQLite backup file is created successfully     | PASS   |
| TC-BKP-005   | Verify backup process exit code       | Backup process has completed                       | Successful process returns exit code `0`       | PASS   |
| TC-BKP-006   | Verify backup file exists             | Backup operation has completed                     | Generated backup file exists                   | PASS   |
| TC-BKP-007   | Verify backup file size               | Backup file has been created                       | Backup file size is greater than zero          | PASS   |
| TC-BKP-008   | Test backup with unavailable database | Database server is unavailable                     | Backup fails with a clear error message        | PASS   |
| TC-BKP-009   | Test backup with missing utility      | Required database utility is unavailable           | Backup fails without reporting success         | PASS   |

### 22.4 Restore Test Cases
| Test Case ID | Test Description                 | Preconditions                            | Expected Result                              | Status |
| ------------ | -------------------------------- | ---------------------------------------- | -------------------------------------------- | ------ |
| TC-RST-001   | Restore MySQL backup             | Valid MySQL backup exists                | MySQL database is restored successfully      | PASS   |
| TC-RST-002   | Restore PostgreSQL backup        | Valid PostgreSQL backup exists           | PostgreSQL database is restored successfully | PASS   |
| TC-RST-003   | Restore MongoDB backup           | Valid MongoDB backup exists              | MongoDB database is restored successfully    | PASS   |
| TC-RST-004   | Restore SQLite backup            | Valid SQLite backup exists               | SQLite database is restored successfully     | PASS   |
| TC-RST-005   | Restore from missing backup file | Backup file does not exist               | Restore fails with a clear error message     | PASS   |
| TC-RST-006   | Restore from invalid backup file | Invalid or empty backup file is provided | Restore is rejected                          | PASS   |

### 22.5 Backup Validation Test Cases
| Test Case ID | Test Description                | Preconditions                | Expected Result                | Status |
| ------------ | ------------------------------- | ---------------------------- | ------------------------------ | ------ |
| TC-VAL-001   | Validate valid backup file      | Valid backup file exists     | Validation succeeds            | PASS   |
| TC-VAL-002   | Validate missing backup file    | Backup file does not exist   | Validation fails               | PASS   |
| TC-VAL-003   | Validate empty backup file      | Zero-byte backup file exists | Validation fails               | PASS   |
| TC-VAL-004   | Validate unreadable backup file | Backup file cannot be read   | Validation fails with an error | PASS   |

### 22.6 Compression Test Cases
| Test Case ID | Test Description                    | Preconditions               | Expected Result                           | Status |
| ------------ | ----------------------------------- | --------------------------- | ----------------------------------------- | ------ |
| TC-CMP-001   | Compress valid backup file          | Valid backup file exists    | `.gz` compressed file is created          | PASS   |
| TC-CMP-002   | Verify compressed file exists       | Compression completed       | Compressed file exists                    | PASS   |
| TC-CMP-003   | Verify compressed file is not empty | Compressed file exists      | Compressed file size is greater than zero | PASS   |
| TC-CMP-004   | Compress missing backup file        | Source file does not exist  | Compression fails with a clear error      | PASS   |
| TC-CMP-005   | Test compression failure handling   | Compression operation fails | Application reports compression failure   | PASS   |

### 22.7 Local Storage Test Cases
| Test Case ID | Test Description                      | Preconditions                           | Expected Result                       | Status |
| ------------ | ------------------------------------- | --------------------------------------- | ------------------------------------- | ------ |
| TC-LCL-001   | Store backup locally                  | Valid backup file and destination exist | Backup is stored successfully         | PASS   |
| TC-LCL-002   | Store backup in unavailable directory | Destination is unavailable              | Local storage fails with an error     | PASS   |
| TC-LCL-003   | Verify stored backup                  | Backup has been stored                  | Backup file exists in the destination | PASS   |
| TC-LCL-004   | Test local storage permission failure | Destination is not writable             | Application reports storage failure   | PASS   |

### 22.8 AWS S3 Test Cases
| Test Case ID | Test Description             | Preconditions                                | Expected Result                                        | Status |
| ------------ | ---------------------------- | -------------------------------------------- | ------------------------------------------------------ | ------ |
| TC-S3-001    | Upload backup to S3          | AWS credentials and S3 bucket are configured | Backup uploads successfully                            | PASS   |
| TC-S3-002    | Verify S3 upload             | Backup upload has completed                  | Backup object is available in the configured S3 bucket | PASS   |
| TC-S3-003    | Test invalid AWS credentials | Invalid AWS credentials are configured       | S3 upload fails with an appropriate error              | PASS   |
| TC-S3-004    | Test invalid S3 bucket       | Configured bucket is unavailable             | S3 upload fails without reporting success              | PASS   |
| TC-S3-005    | Test S3 permission failure   | IAM permissions are insufficient             | Application reports S3 upload failure                  | PASS   |

### 22.9 Scheduling Test Cases
| Test Case ID | Test Description                   | Preconditions                             | Expected Result                          | Status |
| ------------ | ---------------------------------- | ----------------------------------------- | ---------------------------------------- | ------ |
| TC-SCH-001   | Start scheduled backup             | Scheduler is configured                   | Backup starts at the configured schedule | PASS   |
| TC-SCH-002   | Verify scheduled backup completion | Scheduled backup has started              | Backup completes successfully            | PASS   |
| TC-SCH-003   | Test scheduled backup failure      | Database or backup utility is unavailable | Scheduler reports backup failure         | PASS   |

### 22.10 Error Handling Test Cases
| Test Case ID | Test Description                    | Preconditions                      | Expected Result                         | Status |
| ------------ | ----------------------------------- | ---------------------------------- | --------------------------------------- | ------ |
| TC-ERR-001   | Test invalid database configuration | Invalid configuration is provided  | Application reports configuration error | PASS   |
| TC-ERR-002   | Test database connection failure    | Database is unavailable            | Application reports connection failure  | PASS   |
| TC-ERR-003   | Test backup process failure         | Backup utility returns an error    | Application reports backup failure      | PASS   |
| TC-ERR-004   | Test file operation failure         | File operation cannot be completed | Application reports file error          | PASS   |
| TC-ERR-005   | Test compression failure            | Compression cannot be completed    | Application reports compression failure | PASS   |
| TC-ERR-006   | Test S3 failure                     | S3 operation fails                 | Application reports S3 failure          | PASS   |

### 22.11 Security Test Cases
| Test Case ID | Test Description                               | Preconditions                  | Expected Result                                               | Status |
| ------------ | ---------------------------------------------- | ------------------------------ | ------------------------------------------------------------- | ------ |
| TC-SEC-001   | Verify database credentials are not hard-coded | Source code is reviewed        | Database passwords are not stored directly in source code     | PASS   |
| TC-SEC-002   | Verify AWS credentials are not hard-coded      | Source code is reviewed        | AWS secret credentials are not stored directly in source code | PASS   |
| TC-SEC-003   | Verify sensitive data is not logged            | Application logging is enabled | Passwords and secret keys are not displayed in logs           | PASS   |
| TC-SEC-004   | Verify GitHub does not contain secrets         | Repository is reviewed         | Sensitive credentials are not committed                       | PASS   |

### 22.12 CLI Test Cases
| Test Case ID | Test Description              | Preconditions                   | Expected Result                           | Status |
| ------------ | ----------------------------- | ------------------------------- | ----------------------------------------- | ------ |
| TC-CLI-001   | Display application help      | Application JAR is available    | Help information is displayed             | PASS   |
| TC-CLI-002   | Execute backup from CLI       | Database configuration is valid | Backup operation starts successfully      | PASS   |
| TC-CLI-003   | Execute restore from CLI      | Valid backup is available       | Restore operation starts successfully     | PASS   |
| TC-CLI-004   | Execute invalid CLI operation | Invalid command is provided     | Application displays an appropriate error | PASS   |

### 22.13 Testing Result
The test cases cover the major functionality of the Database Backup Utility, including:
Database Connection
        |
        v
Backup
        |
        v
Validation
        |
        v
Compression
        |
        v
Local Storage
        |
        v
AWS S3 Storage
        |
        v
Restore
        |
        v
Scheduling
        |
        v
CLI
        |
        v
Error Handling
        |
        v
Security
A feature should be considered successfully tested only when the corresponding test cases have been executed and the actual results match the expected results.

## 23. Build Instructions
The Database Backup Utility uses Maven for project build and dependency management.
Before building the application, make sure Java 21 and Maven are installed and available from the command line.

### 23.1 Verify Java
Open Command Prompt or Terminal and run:
java -version
The application requires Java 21 or a compatible JDK.

Example:
java version "21.x.x"

### 23.2 Verify Maven
Check the Maven installation:
```cmd
mvn -version
Maven should display the installed Maven version and the Java version being used.

### 23.3 Open the Project Directory
Open Command Prompt or Terminal and navigate to the project directory.

Example:
```cmd
cd E:\Hanok_Stackly\database-backup-utility
The project directory should contain:
database-backup-utility/
├── pom.xml
├── README.md
└── src/

### 23.4 Clean the Previous Build
Before creating a new build, clean the previous Maven build output:
```cmd
mvn clean
This removes the previous `target/` directory and generated build files.

### 23.5 Compile the Application
Compile the source code using:
```cmd
mvn compile
Maven compiles the Java source files and reports any compilation errors.

### 23.6 Run Tests
Execute the project's tests using:
```cmd
mvn test

This compiles the test source files and executes the configured test cases.
A successful test execution should complete without test failures.

### 23.7 Package the Application
Create the application package using:
```cmd
mvn package
This command performs the Maven build lifecycle and creates the application artifact in the `target/` directory.

The generated files can be checked using:
dir target

### 23.8 Complete Build
A typical complete build sequence is:
mvn clean
mvn compile
mvn test
mvn package

The workflow is:
Source Code
     |
     v
mvn clean
     |
     v
mvn compile
     |
     v
mvn test
     |
     v
mvn package
     |
     v
target/
     |
     v
Application Artifact

### 23.9 Build Output
After a successful Maven package operation, the generated build files are placed inside:
target/

Example project structure:
database-backup-utility/
│
├── pom.xml
├── README.md
│
├── src/
│   ├── main/
│   └── test/
│
└── target/
The exact JAR filename depends on the project's `pom.xml` configuration.

### 23.10 Build Failure
If the build fails, Maven displays the corresponding error information in the command-line output.

Common causes include:
* Java version mismatch
* Compilation errors
* Missing Maven dependencies
* Test failures
* Incorrect `pom.xml` configuration
* Missing source files
* Invalid project configuration

Resolve the reported error and run the build again.

### 23.11 Recommended Build Verification
After the build completes successfully, verify:
Java version is correct
        |
        v
Maven is available
        |
        v
Source code compiles
        |
        v
Tests pass
        |
        v
Maven package succeeds
        |
        v
Application artifact exists in target/
The application should only be considered successfully built when the required build and test stages complete successfully.

## 24. Run Instructions
The Database Backup Utility is a Java 21 command-line application.
After successfully building the project, the application can be run from the command line using the generated JAR file or through Maven.

### 24.1 Prerequisites
Before running the application, verify that:
* Java 21 is installed
* Maven is installed
* The project has been successfully built
* Required database software is installed
* Required database command-line utilities are available
* Database configuration is correctly configured
* AWS configuration is available when S3 storage is enabled

Verify Java:
```cmd
java -version

Verify Maven:

```cmd
mvn -version

### 24.2 Build the Application
From the project root directory:

```cmd
mvn clean package

After a successful build, the application artifact is generated inside:
target/

Check the generated files:
```cmd
dir target
Use the actual JAR filename generated by the project's `pom.xml`.

### 24.3 Run the Application
The application can be started using the Java command:
```cmd
java -jar target\database-backup-utility-1.0.0.jar
If the JAR filename is different, replace the filename with the actual JAR generated inside the `target` directory.

### 24.4 Display Help
To display the available command-line options:

```cmd
java -jar target\database-backup-utility-1.0.0.jar --help
The help information provides the available CLI operations supported by the application.

### 24.5 Run Through Maven
The application may also be run through Maven when the project configuration provides the required execution setup.

For example:
```cmd
mvn exec:java
The exact Maven run command depends on the plugins and configuration defined in `pom.xml`.

### 24.6 Database Configuration
Before performing a backup or restore, make sure the required database configuration is available.

Supported databases are:
MySQL
PostgreSQL
MongoDB
SQLite
The application requires the appropriate configuration for the selected database.
For server-based databases, verify that the database server is running.
For SQLite, verify that the configured database file exists and is accessible.

### 24.7 Verify External Database Utilities
Before running backup or restore operations, verify the required command-line utilities.

MySQL:
```cmd
mysqldump --version
mysql --version

PostgreSQL:
```cmd
pg_dump --version
pg_restore --version
psql --version

MongoDB:
```cmd
mongodump --version
mongorestore --version

SQLite:
Verify that the configured SQLite database file exists and is accessible.

### 24.8 Run Backup
Start the application and select or execute the required backup operation according to the CLI options provided by the application.

The general workflow is:
Start Application
       |
       v
Load Configuration
       |
       v
Select Database
       |
       v
Test Connection
       |
       v
Create Backup
       |
       v
Validate Backup
       |
       v
Compress (if enabled)
       |
       v
Local Storage
       |
       v
S3 Storage (if enabled)
       |
       v
Backup Completed

### 24.9 Run Restore
To restore a database, provide a valid backup file and the required database configuration.
The general workflow is:
Start Application
       |
       v
Select Database
       |
       v
Select Backup File
       |
       v
Validate Backup
       |
       v
Restore Database
       |
       v
Verify Restore
       |
       v
Restore Completed

### 24.10 Run with AWS S3 Storage
When S3 storage is enabled, ensure that:
* AWS credentials are available through the configured credential provider
* The S3 bucket exists
* The configured AWS region is correct
* Required S3 permissions are available
* Network access to Amazon S3 is available

The workflow becomes:
Backup
   |
   v
Validation
   |
   v
Compression (if enabled)
   |
   v
Local Storage
   |
   v
S3 Upload
   |
   v
Backup Completed

### 24.11 Scheduled Backups
When scheduling is enabled and configured, `BackupScheduler.java` can be used to execute backup operations according to the configured schedule.
The scheduler should start the backup automatically and report whether the scheduled operation succeeded or failed.

### 24.12 Verify the Backup
After a successful backup, verify that the generated backup file:
* Exists
* Is readable
* Is not zero bytes
* Has the expected filename
* Is available in the configured local storage location
* Is available in S3 when S3 storage is enabled

Example:
```cmd
dir E:\DatabaseBackups

The actual backup directory depends on the application's configuration.

### 24.13 Run Verification Workflow
A complete run can be verified using:

```text
Java 21
   |
   v
Maven Build
   |
   v
Application Start
   |
   v
Database Connection
   |
   v
Backup / Restore
   |
   v
Validation
   |
   v
Compression
   |
   v
Local Storage
   |
   v
S3 Storage (optional)
   |
   v
Operation Result


### 24.14 Run Troubleshooting
If the application does not run correctly, check:
1. Java version
2. Maven installation
3. Build result
4. Generated JAR file
5. Database server status
6. Database configuration
7. External database utilities
8. Backup directory permissions
9. AWS configuration when S3 is enabled
10. Application error messages

The application should only report a successful backup or restore when the required operation has completed successfully.

## 25. Future Enhancements and Conclusion

### 25.1 Future Enhancements
The Database Backup Utility provides a modular foundation for database backup, restore, compression, validation, scheduling, local storage, and Amazon S3 storage.
The following enhancements can be considered for future versions.

#### 25.1.1 Additional Database Support
Support can be extended to additional database management systems such as:
Oracle Database
Microsoft SQL Server
MariaDB
Redis
Cassandra
This would allow the utility to support a wider range of database environments.

#### 25.1.2 Advanced Scheduling
The scheduling functionality can be enhanced to support more flexible backup schedules, including:
* Daily backups
* Weekly backups
* Monthly backups
* Custom backup intervals
* Multiple scheduled backup jobs
* Configurable backup retention periods

#### 25.1.3 Backup Retention and Cleanup
A future version could automatically manage old backup files.
For example:
New Backup
    |
    v
Store Backup
    |
    v
Check Retention Policy
    |
    v
Delete Expired Backups
This can help prevent local and cloud storage from growing indefinitely.

#### 25.1.4 Encryption
Backup files could be encrypted before being stored locally or uploaded to Amazon S3.
A future workflow could be:
Database
   |
   v
Backup
   |
   v
Validation
   |
   v
Compression
   |
   v
Encryption
   |
   v
Local Storage / S3
Encryption would provide additional protection for backup data containing sensitive information.

#### 25.1.5 Backup Integrity Improvements
Future versions could provide stronger backup integrity verification using checksums or cryptographic hashes.

For example:
Backup File
    |
    v
Generate SHA-256 Checksum
    |
    v
Store Checksum
    |
    v
Verify Backup Later
This can help detect accidental or unexpected changes to backup files.

#### 25.1.6 Cloud Storage Expansion
The storage architecture can be extended to support additional cloud-storage providers.

Possible future providers include:
Amazon S3
Google Cloud Storage
Microsoft Azure Blob Storage
The existing storage abstraction can make it easier to add additional providers.

#### 25.1.7 Improved CLI
The command-line interface could be enhanced with additional options for:
* Selecting database type
* Specifying backup locations
* Selecting compression
* Enabling or disabling S3 upload
* Selecting backup files
* Scheduling backups
* Viewing backup history
* Displaying detailed operation status

#### 25.1.8 Monitoring and Notifications
Future versions could provide notifications when scheduled backups succeed or fail.

Possible notification mechanisms include:
Email
System Notifications
Webhook
Monitoring Service
This would make the utility more suitable for automated backup environments.

#### 25.1.9 Backup History
A future version could maintain backup metadata such as:
Backup Date
Database Type
Backup File
File Size
Compression Status
Storage Location
S3 Upload Status
Backup Status
This would allow users to track previous backup operations.

#### 25.1.10 Improved Testing
Testing can be expanded with:
* Additional unit tests
* More integration tests
* Failure scenario testing
* Cross-platform testing
* Automated CI/CD testing
* Performance testing
* Large database backup testing

### 25.2 Conclusion
The Database Backup Utility provides a centralized command-line solution for performing database backup and restore operations across multiple database systems.

The application supports:
MySQL
PostgreSQL
MongoDB
SQLite

The utility provides a modular structure containing separate components for:
Backup
Restore
Compression
Local Storage
AWS S3 Storage
Scheduling
Validation
Configuration
Error Handling

The overall application workflow is:
Database
    |
    v
Connection Test
    |
    v
Backup
    |
    v
Validation
    |
    v
Compression (optional)
    |
    +------------------+
    |                  |
    v                  v
Local Storage       S3 Storage
    |                  |
    +--------+---------+
             |
             v
        Backup Complete

The project demonstrates the use of Java 21, Maven, Java NIO, `ProcessBuilder`, GZIP compression, database command-line utilities, and AWS S3 integration.
The modular design also provides a foundation for future improvements such as backup encryption, retention policies, additional database systems, additional cloud providers, advanced scheduling, monitoring, notifications, and improved automated testing.
Overall, the Database Backup Utility is designed to provide a reliable and extensible foundation for managing database backup and restore operations through a command-line application.

