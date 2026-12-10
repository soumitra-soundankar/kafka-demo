## Getting Started with Kafka and Schema Registry

Steps to run kafka and schema registry locally on docker

#### Download kafka docker image

```docker pull apache/kafka:4.1.1```

---

#### Create network
``` docker network create kafka-net ```

---
#### Start Kafka

* Run below command if you **dont** want to override default values
```
docker run -d --name kafka -p 9092:9092 apache/kafka:4.1.1
```
* Run below command if you want to override default values
```
docker run -d \
--name kafka \
--network kafka-net \
-p 9092:9092 \
-e KAFKA_NODE_ID=1 \
-e KAFKA_PROCESS_ROLES=broker,controller \
-e KAFKA_LISTENERS=PLAINTEXT://0.0.0.0:9092,CONTROLLER://0.0.0.0:9093,INTERNAL://0.0.0.0:29092 \
-e KAFKA_ADVERTISED_LISTENERS=PLAINTEXT://localhost:9092,INTERNAL://kafka:29092 \
-e KAFKA_CONTROLLER_LISTENER_NAMES=CONTROLLER \
-e KAFKA_LISTENER_SECURITY_PROTOCOL_MAP=CONTROLLER:PLAINTEXT,PLAINTEXT:PLAINTEXT,INTERNAL:PLAINTEXT \
-e KAFKA_CONTROLLER_QUORUM_VOTERS=1@kafka:9093 \
-e KAFKA_INTER_BROKER_LISTENER_NAME=INTERNAL \
-e KAFKA_OFFSETS_TOPIC_REPLICATION_FACTOR=1 \
-e KAFKA_TRANSACTION_STATE_LOG_REPLICATION_FACTOR=1 \
-e KAFKA_TRANSACTION_STATE_LOG_MIN_ISR=1 \
-e KAFKA_GROUP_INITIAL_REBALANCE_DELAY_MS=0 \
apache/kafka:4.1.1
```
---

#### Download Confluent Schema Registry
```docker pull confluentinc/cp-schema-registry:7.7.1```

---

#### Start schema registry

```
docker run -d \                   
--name local-schema-registry \
--network kafka-net \
-p 8081:8081 \
-e SCHEMA_REGISTRY_HOST_NAME=local-schema-registry \
-e SCHEMA_REGISTRY_KAFKASTORE_BOOTSTRAP_SERVERS=PLAINTEXT://kafka:29092 \
confluentinc/cp-schema-registry:7.7.1
```
---

#### Execute command inside container
```docker exec -it kafka-docker-container bash```

---
#### Create topic
```./kafka-topics.sh --create --topic my-first-topic --bootstrap-server localhost:9092 --partitions 1 --replication-factor 1```

---
#### List topic
```./kafka-topics.sh --list --bootstrap-server localhost:9092```

---
#### Consume topic messages
```./kafka-console-consumer.sh --bootstrap-server localhost:9092 --topic my-first-topic --from-beginning```

---
#### Stop Kafka
```docker stop kafka```

---
#### Stop Schema Registry 
```docker stop local-schema-registry```

---
#### To remove container

```docker rm -f local-schema-registry```

---
