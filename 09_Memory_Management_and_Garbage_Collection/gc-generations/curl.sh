#!/usr/bin/env bash

curl http://localhost:8906/api/gc/collectors

curl http://localhost:8906/api/gc/collectors/catalog

curl http://localhost:8906/api/gc/generations

curl --request POST 'http://localhost:8906/api/gc/allocate?arrays=20000&kilobytes=4'

curl http://localhost:8906/api/gc/generations

curl --request POST 'http://localhost:8906/api/gc/allocate?arrays=0&kilobytes=4'
