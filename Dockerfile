FROM fedora:44
WORKDIR /app
COPY target/oda-payment-service /app
COPY src/main/resources/yoomoney-ru.pem /etc/pki/ca-trust/source/anchors/
COPY src/main/resources/yoomoney-ru-chain.pem /etc/pki/ca-trust/source/anchors/
RUN update-ca-trust extract

CMD ["./oda-payment-service"]
