# Implementación de un sistema de procesamiento de eventos en tiempo real

Como desarrollador backend en una empresa fintech, necesitas implementar un sistema que procese eventos en tiempo real provenientes de múltiples orígenes (por ejemplo, transacciones de pagos, notificaciones de fraude, actualizaciones de saldos). El sistema debe ser resiliente, escalable y confiable, manejando flujos de eventos de manera eficiente y asegurando que los eventos sean procesados correctamente incluso en condiciones de alta carga o fallos temporales.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Programación Reactiva |
| **Nivel** | junior-l1 |
| **Tipo** | practical |
| **Tiempo estimado** | 8 horas |

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Obtener el proyecto base funcional enviando el Código Base a un asistente de IA, que lo analizará, corregirá errores y generará un ZIP listo para usar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Asegúrate de tener instalado para ejecutar el proyecto: Un IDE o editor de código.
- Copia todo el contenido del campo **Código Base** de este reto — incluyendo el texto de instrucciones que aparece al inicio.
- Abre un asistente de IA (Claude en claude.ai, ChatGPT o Gemini — se recomienda Claude), pega el contenido copiado en el chat y envíalo.
- El asistente analizará los archivos, corregirá errores y generará un archivo ZIP descargable. Descárgalo y extráelo en la carpeta donde quieras trabajar.
- Verifica que el proyecto arranca sin errores.

**Entregable:** El proyecto compila/arranca sin errores.

<details>
<summary>Pistas de conocimiento</summary>

- Copia el Código Base completo incluyendo el texto de instrucciones al inicio — esas instrucciones le indican al asistente exactamente qué hacer con los archivos.
- Si el asistente no genera el ZIP automáticamente al terminar el análisis, escríbele: "genera el ZIP ahora".
- Si el proyecto tiene errores al arrancar, comparte el mensaje de error con el mismo asistente para que lo corrija.

</details>

### Fase 1: Configuración del entorno de procesamiento de eventos

**Objetivo:** Establecer un entorno básico para el procesamiento de eventos en tiempo real.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Define los orígenes de eventos y sus características (por ejemplo, frecuencia de eventos, tipos de eventos).
- Establece los requisitos de resiliencia, escalabilidad y confiabilidad para el sistema.
- Identifica los posibles puntos de falla y cómo manejarlos.

**Entregable:** Documentación del entorno de procesamiento de eventos, incluyendo los orígenes de eventos, requisitos del sistema y posibles puntos de falla.

<details>
<summary>Pistas de conocimiento</summary>

- Considera la importancia de la idempotencia en el procesamiento de eventos.
- Piensa en cómo manejar la consistencia eventual entre diferentes fuentes de eventos.

</details>

### Fase 2: Implementación de operadores de Project Reactor

**Objetivo:** Implementar operadores de Project Reactor para manejar flujos de eventos.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Selecciona los operadores adecuados de Project Reactor para filtrar, transformar y combinar flujos de eventos.
- Implementa la lógica para manejar eventos individuales y flujos de eventos completos.
- Asegura que el sistema maneje correctamente eventos duplicados y fuera de orden.

**Entregable:** Código que implementa operadores de Project Reactor para manejar flujos de eventos, incluyendo la lógica para filtrar, transformar y combinar eventos.

<details>
<summary>Pistas de conocimiento</summary>

- Considera el uso de operadores como `filter`, `map`, `concat`, `merge` y `reduce`.
- Piensa en cómo manejar eventos fuera de orden y duplicados utilizando operadores adecuados.

</details>

### Fase 3: Garantizar la resiliencia y escalabilidad del sistema

**Objetivo:** Asegurar que el sistema sea resiliente y escalable ante condiciones de alta carga o fallos temporales.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Implementa mecanismos para manejar fallos temporales y recuperarse de ellos.
- Asegura que el sistema pueda escalar horizontalmente para manejar aumentos en la carga de eventos.
- Prueba el sistema bajo condiciones de alta carga y verifica su resiliencia y escalabilidad.

**Entregable:** Código que implementa mecanismos de resiliencia y escalabilidad, incluyendo pruebas bajo condiciones de alta carga.

<details>
<summary>Pistas de conocimiento</summary>

- Considera el uso de técnicas como reintentos con retroceso exponencial y circuitos de falla.
- Piensa en cómo particionar y distribuir la carga de eventos para escalar horizontalmente.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué son los operadores de Project Reactor y cómo se utilizan para manejar flujos de eventos?
- **paraQueSirve**: ¿Para qué sirve garantizar la resiliencia y escalabilidad del sistema de procesamiento de eventos?
- **comoSeUsa**: ¿Cómo se utilizan los operadores de Project Reactor para filtrar, transformar y combinar flujos de eventos?
- **erroresComunes**: ¿Cuáles son los errores comunes al manejar flujos de eventos y cómo se pueden evitar?
- **queDecisionesImplica**: ¿Qué decisiones implica garantizar la resiliencia y escalabilidad del sistema de procesamiento de eventos?

## Criterios de Evaluacion

- Implementación correcta de operadores de Project Reactor para manejar flujos de eventos.
- Garantía de resiliencia y escalabilidad del sistema bajo condiciones de alta carga.
- Manejo correcto de eventos duplicados y fuera de orden.
- Documentación clara y completa del entorno de procesamiento de eventos y decisiones tomadas.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
