# 💱 Conversor de Monedas (Java)

Este es un proyecto de consola en Java que permite convertir valores entre distintas monedas usando una API de tipo de cambio en tiempo real.

## 📌 Funcionalidades

- Conversión entre monedas:
    - Peso argentino (ARS) ↔ Dólar estadounidense (USD)
    - Peso argentino (ARS) ↔ Euro (EUR)
    - Peso argentino (ARS) ↔ Real brasileño (BRL)
- Lectura dinámica del tipo de cambio desde una API externa
- Validación de entradas del usuario
- Manejo de errores y entradas inválidas

## 🚀 Tecnologías

- Java 17+ (se recomienda una versión moderna)
- API: [ExchangeRate API](https://www.exchangerate-api.com/)
- Librería de JSON: `Gson` (Google)


## ⚙️ Requisitos

- JDK 17 o superior
- Acceso a Internet
- Clave API gratuita de [ExchangeRate API](https://www.exchangerate-api.com/)

## 🔑 Configuración de la API

1. Registrate en [ExchangeRate API](https://www.exchangerate-api.com/) para obtener una **API Key**.
2. En la clase `ConsultaExchange.java`, reemplazá el valor de `[YOUR_API_KEY]`



