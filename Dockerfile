FROM fedora:44
WORKDIR /app
COPY target/oda-payment-service /app

CMD ["./oda-payment-service"]
