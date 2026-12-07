# HandVR — Android nativo (sem Unity)

Esta branch adiciona controle de inclinação pelo acelerômetro ao app Android nativo em Kotlin, mantendo CameraX e MediaPipe Tasks Vision.

## Recursos
- Captura da câmera com CameraX.
- MediaPipe Hand Landmarker em modo VIDEO.
- Detecção inicial de pinça, palma aberta e punho.
- Alternância entre layout celular e VR Box com visualização duplicada.
- Controle básico de inclinação pelo acelerômetro, sem exigir giroscópio.
- Filtro para reduzir tremores e botão **Centralizar visão** para calibrar a posição neutra.
- Inclinação vertical e lateral exibidas na tela e aplicadas como pequeno deslocamento da prévia.

## Limite importante
O acelerômetro mede a gravidade e permite estimar inclinação. Ele não mede rotação horizontal contínua (yaw) de forma confiável. Esta versão desloca a prévia da câmera conforme a inclinação; não é rastreamento 360°, não fornece orientação completa da cabeça e não cria uma cena 3D panorâmica.

## Gerar APK pelo GitHub
1. Abra **Actions** no repositório.
2. Selecione **Build HandVR Android APK**.
3. Execute manualmente na branch `feature/accelerometer-look-control`.
4. Aguarde o job terminar e baixe o artefato **HandVR-debug**.

O workflow também compila automaticamente em pushes nas branches `feature/native-android` e `feature/accelerometer-look-control`.

## Requisitos
- Android 7.0 (API 24) ou superior.
- Permissão da câmera.
- Acelerômetro disponível no aparelho.
- Internet na primeira compilação do Gradle para baixar dependências.

## Limitações conhecidas
- Precisa ser compilado no Actions e testado em aparelho real.
- O layout VR Box ainda duplica a imagem; não há correção óptica ou calibração de lentes.
- Câmeras USB UVC ainda não estão implementadas.
- Reconhecimento de gestos usa heurísticas simples.
- Desempenho do MediaPipe varia por aparelho.
- O modelo MediaPipe mantém sua licença e avisos originais.
