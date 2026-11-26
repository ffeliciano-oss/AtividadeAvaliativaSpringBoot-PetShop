document.getElementById("forms").addEventListener("submit", function(event){
    event.preventDefault();
    const dados = new FormData();
    dados.append("nome", document.getElementById("nome").value);
    dados.append("tipo", document.getElementById("tipo").value);
    dados.append("raca", document.getElementById("raca").value);
    dados.append("idade", document.getElementById("idade").value);
    dados.append("sexo", document.getElementById("sexo").value);
    dados.append("tutor", document.getElementById("tutor").value);
    dados.append("foto", document.getElementById("foto").files[0]);


    fetch('http://localhost:8080/animais/create', {
        method: "POST",
        body: dados
    })

    .then(response => {
        if (!response.ok) {
            throw new Error("Erro ao cadastrar animal");
        }

        return response.json();
    })

    .then(data => {
        alert("Jogo cadastrado com sucesso!");
        document.getElementById("forms").reset();
    })

    .catch(error => {
        alert("Erro ao cadastrar: " + error.message);
    });

});