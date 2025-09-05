# Documento de Requisitos – EcoColeta

## 1. Introdução

O **EcoColeta** é um sistema de gestão e consulta de pontos de coleta seletiva de resíduos. Ele visa facilitar a visualização e administração desses pontos, contribuindo para a conscientização ambiental e para a correta destinação de resíduos recicláveis.

O sistema será composto por:

* **Backend**: API REST em **Spring Boot** para CRUD de pontos de coleta.
* **Frontend**: Aplicação em **React** integrando **Leaflet.js** para exibição geográfica dos pontos no mapa.

---

## 2. Stakeholders (fictícios)

* **Maria Oliveira** – Gestora Ambiental da Prefeitura: responsável por manter os pontos de coleta atualizados.
* **Ana Ferreira** – Cidadã interessada em localizar pontos de coleta próximos.
* **Associação VerdeVivo** – ONG parceira que utiliza os dados para campanhas de reciclagem.
* **Secretaria de Meio Ambiente** – Órgão fiscalizador que acompanha o funcionamento do sistema.

---

## 3. Requisitos Funcionais (RF)

**RF1.** O sistema deve permitir o **cadastro, edição, exclusão e consulta (CRUD)** de pontos de coleta (endereço, latitude, longitude).

**RF2.** O sistema deve disponibilizar uma **API REST** para que o frontend consuma os dados de pontos de coleta.

**RF3.** O frontend deve exibir os pontos de coleta em um **mapa interativo**.

**RF4.** O sistema deve permitir a **visualização detalhada** de um ponto de coleta (endereço, tipos aceitos, horário de funcionamento).

**RF4.** O frontend deve exibir os detalhes dos pontos de coleta quando o usuário clicar no ícone.

---

## 4. Requisitos Não Funcionais (RNF)

**RNF1.** O backend deve ser implementado em **Spring Boot**, garantindo modularidade e fácil manutenção.

**RNF2.** O frontend deve ser desenvolvido em **React**, utilizando **Leaflet.js** para visualização dos pontos no mapa.

**RNF3.** O sistema deve seguir o padrão de arquitetura **cliente-servidor**, garantindo separação entre backend e frontend.

**RNF4.** A comunicação entre frontend e backend deve ser feita via **JSON** sobre **HTTP/HTTPS**.

**RNF5.** O sistema deve ter **boa usabilidade**, com interface responsiva e intuitiva para usuários em dispositivos móveis e desktops.

---

## 5. Considerações Finais

O EcoColeta permitirá que cidadãos encontrem pontos de coleta próximos e que gestores ambientais mantenham os dados atualizados. A arquitetura cliente-servidor baseada em Spring Boot e React garante escalabilidade e simplicidade para futuras melhorias.
