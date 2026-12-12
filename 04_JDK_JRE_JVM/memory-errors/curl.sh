#!/usr/bin/env bash

curl http://localhost:8405/memory/areas

curl http://localhost:8405/memory/stack-overflow

curl http://localhost:8405/memory/heap

curl "http://localhost:8405/memory/metaspace?classes=2000"
