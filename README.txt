*****************************************************
**** core_springboot in Eclipse 2026-09 (4.41.0) ****
*****************************************************


=====================
A. Spring Boot 4.1.0:
=====================

01. Get Spring Boot Version:
	Method A. Check the jar files under Maven Dependencies in the Package Explorer.
	Method B. Check the pom.xml file.


=======================
B. JUnit Jupiter 6.0.3:
=======================

01. Get JUnit Version:
	Method A. Check the jar files under Maven Dependencies in the Package Explorer.
	Method B. Check the pom.xml file.


=======================
C. Hibernate/JPA 7.4.1:
=======================

01. Get Hibernate Version:
	Method A. Check the jar files for hibernate-core under Maven Dependencies in the Package Explorer.

02. Get JPA Version:
	For Hibernate 7.4.x.Final -> JPA (Jakarta Persistence) 4.0 / 3.2


===================
D. PostgreSQL 18.6:
===================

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


===============
E. MySQL 5.7.26
===============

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


===============
F. Kafka 4.2.1:
===============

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


========================
G. SPRING SECURITY 7.1.0
========================

01. Get version:
	Check the dependencies such as spring-security-config-<VERSION>.jar, spring-security-core-<VERSION>.jar, or 
	spring-security-web-<VERSION>.jar.

==============================
H. List of Actuator Endpoints:
==============================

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