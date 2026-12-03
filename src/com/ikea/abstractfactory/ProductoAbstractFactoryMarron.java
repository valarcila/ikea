package com.ikea.abstractfactory;

public class ProductoAbstractFactoryMarron implements ProductoAbstractFactory {
	@Override
	public Producto crearPelucheMono() {
        return crearPelucheMono(RandomizadorPelucheMono.randomTipoPelucheMono(),
        						RandomizadorPelucheMono.randomPrecio(ConstantesAbstractFactory.PELUCHEMONO_PRECIO_MIN, ConstantesAbstractFactory.PELUCHEMONO_PRECIO_MAX),
        						RandomizadorPelucheMono.randomTamanio(),
        						RandomizadorPelucheMono.randomComplementos());
	}
	
	@Override
	public Producto crearPelucheMono(TypePelucheMono tipo, Double precio, TypeTamanio tamanio, Boolean complementos) {
		return new PelucheMonoMarron(tipo,precio,tamanio,complementos);
	}

	@Override
	public Producto crearLampara() {
		return crearLampara(RandomizadorLampara.randomTipoLampara(),
							RandomizadorLampara.randomPrecio(ConstantesAbstractFactory.LAMPARA_PRECIO_MIN, ConstantesAbstractFactory.LAMPARA_PRECIO_MAX),
							RandomizadorLampara.randomTamanio(),
							RandomizadorLampara.randomAltura(ConstantesAbstractFactory.LAMPARA_ALTURA_MIN, ConstantesAbstractFactory.LAMPARA_ALTURA_MAX));
	}
	
	@Override
	public Producto crearLampara(TypeLampara tipo, Double precio, TypeTamanio tamanio, Integer altura) {
		return new LamparaMarron(tipo,precio,tamanio,altura);
	}

	@Override
	public Producto crearMesa() {
		return crearMesa(RandomizadorMesa.randomTipoMesa(),
						 RandomizadorMesa.randomPrecio(ConstantesAbstractFactory.MESA_PRECIO_MIN, ConstantesAbstractFactory.MESA_PRECIO_MAX),
						 RandomizadorMesa.randomPatas(ConstantesAbstractFactory.MESA_PATAS_MIN, ConstantesAbstractFactory.MESA_PATAS_MAX));
	}
	
	@Override
	public Producto crearMesa(TypeMesa tipo, Double precio, Integer patas) {
		return new MesaMarron(tipo,precio,patas);
	}

	@Override
	public Producto crearSilla() {
		return crearSilla(RandomizadorSilla.randomTipoSilla(),
						  RandomizadorSilla.randomPrecio(ConstantesAbstractFactory.SILLA_PRECIO_MIN, ConstantesAbstractFactory.SILLA_PRECIO_MAX),
						  RandomizadorSilla.randomPatas(ConstantesAbstractFactory.SILLA_PATAS_MIN, ConstantesAbstractFactory.SILLA_PATAS_MAX));
	}
	
	@Override
	public Producto crearSilla(TypeSilla tipo, Double precio, Integer patas) {
		return new SillaMarron(tipo,precio,patas);
	}
	
	@Override
	public String toString() {
		return "Marrón";
	}

}
