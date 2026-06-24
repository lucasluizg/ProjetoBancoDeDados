#!/bin/bash
./gradlew bootRun --args='--spring.main.banner-mode=off' < <(echo -e "2\n6\nbaixa\n7\n1\n0\n0\n")
