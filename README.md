The Arbitrage Engine

Most backend portfolio projects are just glorified spreadsheets. They take data, put it in a database, and show it on a screen. This one has a brain.

The Arbitrage Engine is a financial backend built with Spring Boot. It ingests live currency exchange rates, stores them in a relational database, and runs a heavy Graph Theory algorithm to hunt for market inefficiencies. If there is a way to trade currencies in a circle and end up with more money than you started with, this engine finds it.

Built from scratch to escape tutorial hell and demonstrate enterprise-grade 3-tier architecture.

/ The Brain: Bellman-Ford and Logarithms

To find an infinite money loop, we model the market as a Graph:

The Nodes: Currencies (USD, EUR, JPY).

The Edges: The Exchange Rates.

Normally, to calculate profit across multiple exchanges, you multiply the rates. But Graph Theory algorithms like Bellman-Ford only know how to add distances.

The Mathematical Pivot: To turn multiplication into addition, the engine takes the negative logarithm of every exchange rate. It then runs Bellman-Ford to search the network for a negative weight cycle. If it finds one, it means we found an arbitrage loophole that guarantees a mathematical profit.

/ The Architecture

This project strictly adheres to the 3-Tier Enterprise Architecture:

The Waiter (MarketController): A REST API that catches JSON payloads from the internet and handles network routing.

The Chef (ArbitrageService): The business logic layer that houses the Bellman-Ford algorithm. It operates entirely independent of the network layer.

The Vault (ExchangeRepository and ExchangeRate): The data layer, powered by Spring Data JPA and Hibernate, mapping Java objects directly to an H2 in-memory relational database.

/ Ignition Sequence

Want to see it hunt? Clone the repo and boot it up.

Start the Server
Run ArbitageEngineApplication.java in your IDE. The server will boot up on localhost:8080.

Feed the Market
Inject this synthetic market data into the engine. Notice the math: if you trade USD -> EUR -> JPY -> USD using these rates, it creates a guaranteed 7.1 percent profit loop.

Invoke-RestMethod -Uri http://localhost:8080/load-market -Method POST -Headers @{"Content-Type"="application/json"} -Body '[{"baseCurrency": "USD", "targetCurrency": "EUR", "rate": 0.90}, {"baseCurrency": "EUR", "targetCurrency": "JPY", "rate": 140.00}, {"baseCurrency": "JPY", "targetCurrency": "USD", "rate": 0.0085}]'

Trigger the Hunt
Tell the engine to run the Bellman-Ford graph traversal:

Invoke-RestMethod -Uri http://localhost:8080/check-arbitrage -Method GET

Expected Output:
Arbitrage found! Print Money!

/ Tech Stack

Language: Java 17

Framework: Spring Boot (Web, Data JPA)

Database: H2 (In-Memory SQL)

Concepts: RESTful APIs, Dependency Injection, Graph Theory, Dynamic Programming
