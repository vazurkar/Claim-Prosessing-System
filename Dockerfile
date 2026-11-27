FROM ubuntu:latest
LABEL authors="amey"

ENTRYPOINT ["top", "-b"]