*****************************************************
**** core_springboot in Eclipse 2026-12 (4.42.0) ****
****************** JDK: jdk-26.0.1 ******************
*****************************************************


==================
Spring Boot 4.1.0:
==================

01. Get Spring Boot Version:
	Method A. Check the jar files under Maven Dependencies in the Package Explorer.
	Method B. Check the pom.xml file.


====================
JUnit Jupiter 6.0.3:
====================

01. Get JUnit Version:
	Method A. Check the jar files under Maven Dependencies in the Package Explorer.
	Method B. Check the pom.xml file.


====================
Hibernate/JPA 7.4.1:
====================

01. Get Hibernate Version:
	Method A. Check the jar files for hibernate-core under Maven Dependencies in the Package Explorer.

02. Get JPA Version:
	For Hibernate 7.4.x.Final -> JPA (Jakarta Persistence) 4.0 / 3.2


==========
GIT 2.30.1
==========
01. Get list of modified files:
	A. For all modified, staged, and untracked files grouped by state:
		$ git status (git status -s for compact output)
	B. Unstaged file paths only. Outputs just the paths of modified files you haven't staged yet:
		$ git diff --name-only
	C. Staged file paths only. Lists only the files added to the staging area (git add):
		$ git diff --name-only --cached
	D. All modified file paths (staged and unstaged). Compares your current working directory against your last commit:
		$ git diff --name-only HEAD
	E. Script-friendly list (including deleted files). Outputs tracked files that have been modified or deleted:
		$ git ls-files -m
	F. Last commit only. Prints just the filenames modified in your most recent commit:
		$ git show --name-only --pretty=""
	G. Between two commits or branches. Lists everything changed between two points in history:
		$ git diff --name-only <commit-or-branch-1> <commit-or-branch-2>

02. Stage changes from working directory into Git's staging area (the index):
	A. Stage a specific file:
		$ git add <filename>
	B. Stage multiple specific files:
		$ git add file1.txt file2.txt
	C. Stage a specific folder:
		$ git add src/
	D. Stage all changes (new, modified, and deleted files) in the current directory:
		$ git add .
	E. Stage all changes across the entire repository regardless of which subfolder you are currently in:
		$ git add -A (or git add --all)
	F. Stage only tracked files (modified and deleted files while ignoring brand-new untracked files):
		$ git add -u
	G. Stage parts of a file interactively (review changes chunk by chunk and choose specific lines to stage):
		$ git add -p
	Note:
		git add -A vs. git add .: Both stage all changes from the root directory. However, if you are inside a 
		subfolder, git add -A still stages changes across the entire repository, while git add . only stages 
		changes in your current folder and its subfolders.

03. Unstage files:
	A. Unstage a file:
		$ git restore --staged <filename>
	B. Unstage all files:
		$ git restore --staged .

04. Commit files (commits only save locally):
	A. Commit a file:
		$ git add path/to/file.txt (or git add file1.txt file2.txt ... for multiple files)
		$ git commit -m "Update file.txt"
	   Note: 
	    If the file has been committed before, you can skip git add and commit it directly with 
	    git commit path/to/file.txt -m "Update file.txt"
	B. Commit all files:
		$ git add -A
		$ git commit -m "Describe all your changes"
	Note:
		Shortcut for modified files only: If you haven't created any brand-new (untracked) files, you can stage 
	    and commit all changes to existing files in one line using git commit -am "Describe your changes"

05. Push files (upload to a remote repository):
	A. Push a file:
		$ git add path/to/your-file.txt
		$ git commit -m "Add your-file.txt"
		$ git push origin main
	B. Push all files:
		$ git add -A
		$ git commit -m "Update project files"
		$ git push origin main


================
PostgreSQL 18.6:
================

01. Add To Path (MacOS):
	$ echo 'export PATH="/Library/PostgreSQL/18/bin:$PATH"' >> ~/.zshrc
	$ source ~/.zshrc

02. Get Version:
	$ postgres --version

03. Installation Directories:
	Main Installation Directory: /Library/PostgreSQL/18
	Data Directory: /Library/PostgreSQL/18/data
	Binaries Path: /Library/PostgreSQL/18/bin

04. Start/Stop The Server:
	Start: $ sudo -u postgres /Library/PostgreSQL/18/bin/pg_ctl -D /Library/PostgreSQL/18/data start
	Stop: $ sudo -u postgres /Library/PostgreSQL/18/bin/pg_ctl -D /Library/PostgreSQL/18/data stop -m fast

05. Check If Server Running:
	$ pg_isready


============
MySQL 5.7.26
============

01. Add To Path (MacOS):
	$ echo 'export PATH="/usr/local/mysql/bin:$PATH"' >> ~/.zshrc
	$ source ~/.zshrc

02. Get Version:
	$ mysql --version

03. Installation Directories:
	Main Installation Directory: /usr/local/mysql
	Data Directory: /usr/local/mysql/data
	Binaries Path: /usr/local/mysql/bin
	Error Log: /usr/local/mysql/data/mysqld.local.err

04. Start/Stop The Server:
	Start: $ /usr/local/mysql/support-files/mysql.server start
	Stop: $ /usr/local/mysql/support-files/mysql.server stop

05. Check If Server Running:
	$ ps aux | grep mysqld


============
Kafka 4.2.1:
============

01. Get Kafka Version:
	$ ./kafka-topics.sh --version

02. Download And Extract It:
	$ tar -xzf kafka_2.13-4.3.1.tgz
	$ cd kafka_2.13-4.3.1

03. Generate A Cluster UUID:
	$ KAFKA_CLUSTER_ID="$(./kafka-storage.sh random-uuid)"

04. Format Log Directories:
	$ ./kafka-storage.sh format --standalone -t $KAFKA_CLUSTER_ID -c ../config/server.properties

05. Start/Stop The Kafka Server:
	$ ./kafka-server-start.sh ../config/server.properties
	$ ./kafka-server-stop.sh

06. Create/Delete A Topic:
	$ ./kafka-topics.sh --bootstrap-server localhost:9092 --create --topic my-topic --partitions 3 --replication-factor 1
	$ ./kafka-topics.sh --bootstrap-server localhost:9092 --delete --topic my-topic

07. List All Topics:
	$ ./kafka-topics.sh --bootstrap-server localhost:9092 --list

08. Get Details For A Topic:
	$ ./kafka-topics.sh --bootstrap-server localhost:9092 --describe --topic my-topic

09. Write (Produce) Events Into The Topic:
	$ ./kafka-console-producer.sh --bootstrap-server localhost:9092 --topic my-topic
	> This is my first event
	> This is my second event
	You can stop the producer client with Ctrl-C at any time.

10. Read (Consume) Events From A Topic:
	$ ./kafka-console-consumer.sh --bootstrap-server localhost:9092 --topic my-topic --from-beginning
	This is my first event
	This is my second event

11. List All Consumer Groups:
	$ ./kafka-consumer-groups.sh --bootstrap-server localhost:9092 --list

12. Check Consumer Group Lag (See How Far Behind Your Consumers Are):
	$ ./kafka-consumer-groups.sh --bootstrap-server localhost:9092 --describe --group my-group


=====================
SPRING SECURITY 7.1.0
=====================

01. Get version:
	Check the dependencies such as spring-security-config-<VERSION>.jar, spring-security-core-<VERSION>.jar, or 
	spring-security-web-<VERSION>.jar.

===========================
List of Actuator Endpoints:
===========================

01. Monitoring & Performance:
	http://localhost:8080/actuator/health:
		Shows basic or detailed application health information, including database status, disk space, and custom health indicators.
	http://localhost:8080/actuator/metrics:
		Exposes OS, JVM, and application metrics (such as CPU usage, memory utilization, and thread counts).
	http://localhost:8080/actuator/prometheus:
		Provides the application metrics formatted specifically to be scraped by a Prometheus server.
	http://localhost:8080/actuator/threaddump:
		Performs a thread dump to diagnose application deadlocks, blocked threads, or performance bottlenecks.
	http://localhost:8080/actuator/heapdump:
		Generates and downloads a GZip-compressed heap dump file for memory leak analysis.

02. Configuration & Environment:
	http://localhost:8080/actuator/env:
		Displays the full list of environment properties, including system environment variables, active profiles, and configuration files.
	http://localhost:8080/actuator/configprops:
		Shows a collated list of all configuration properties annotated with @ConfigurationProperties.
	http://localhost:8080/actuator/beans:
		Displays a complete hierarchical list of all Spring beans loaded into the ApplicationContext.
	http://localhost:8080/actuator/conditions:
		Evaluates the auto-configuration report, detailing which conditional configurations matched or failed during startup.
	http://localhost:8080/actuator/mappings:
		Lists all collated URL paths and controller mappings defined in the application.

03. Administration & Logging:
	http://localhost:8080/actuator/loggers:
		Allows you to view and dynamically change the logging level (e.g., switching from INFO to DEBUG) of the application without restarting.
	http://localhost:8080/actuator/caches:
		Exposes all available application caches and allows you to clear them.
	http://localhost:8080/actuator/scheduledtasks:
		Details all scheduled tasks executing within the system.
	http://localhost:8080/actuator/shutdown:
		Allows the application to be gracefully shut down via a POST request (disabled by default for security).

04. General Information & Audit:
	http://localhost:8080/actuator/info:
		Displays arbitrary application information pulled from build properties (like Git commit tags or version details).
	http://localhost:8080/actuator/auditevents:
		Exposes audit event information (e.g., authentication success or failure events).