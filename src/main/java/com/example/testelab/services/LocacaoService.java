package com.example.testelab.services;

import java.time.LocalDate;

import com.example.testelab.models.Filme;
import com.example.testelab.models.Locacao;
import com.example.testelab.models.Usuario;
import com.example.testelab.utils.DataUtils;

public class LocacaoService {

	public Locacao alugarFilme(Usuario usuario, Filme filme) {

		Locacao locacao = new Locacao();
		locacao.setFilme(filme);
		locacao.setUsuario(usuario);
		locacao.setDataLocacao(LocalDate.now());
		locacao.setValor(filme.getPrecoLocacao());

		// Entrega no dia seguinte
		LocalDate dataEntrega = DataUtils.adicionarDias(LocalDate.now(), 1);

		locacao.setDataRetorno(dataEntrega);

		// Salvando a locacao...
		// TODO adicionar método para salvar no banco de dados

		return locacao;
	}

}