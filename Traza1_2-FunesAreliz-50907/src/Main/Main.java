package Main;

import Entidades.*;
import Repositorios.InMemoryRepository;

import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        InMemoryRepository<Empresa> empresaRepository = new InMemoryRepository<>();

        Pais argentina = Pais.builder()
                .Nombre("Argentina")
                .build();

        Provincia buenosAires = Provincia.builder()
                .Nombre("Buenos Aires")
                .pais(argentina)
                .build();

        Localidad caba = Localidad.builder()
                .Nombre("CABA")
                .provincia(buenosAires)
                .build();

        Domicilio sanMartin = Domicilio.builder()
                .Calle("San Martin")
                .Numero(123)
                .cp(5507)
                .localidad(caba)
                .build();

        Localidad laPlata = Localidad.builder()
                .Nombre("La Plata")
                .provincia(buenosAires)
                .build();

        Domicilio aristides = Domicilio.builder()
                .Calle("Aristides")
                .Numero(456)
                .cp(5508)
                .localidad(laPlata)
                .build();

        Provincia cordoba = Provincia.builder()
                .Nombre("Córdoba")
                .pais(argentina)
                .build();

        Localidad cordobaCapital = Localidad.builder()
                .Nombre("Córdoba Capital")
                .provincia(cordoba)
                .build();

        Domicilio sarmiento = Domicilio.builder()
                .Calle("Sarmiento")
                .Numero(31)
                .cp(3506)
                .localidad(cordobaCapital)
                .build();

        Localidad carlosPaz = Localidad.builder()
                .Nombre("Villa Carlos Paz")
                .provincia(cordoba)
                .build();

        Domicilio belgrano = Domicilio.builder()
                .Calle("Belgrano")
                .Numero(45)
                .cp(3467)
                .localidad(carlosPaz)
                .build();

        Sucursal sucursal1 = Sucursal.builder()
                .Nombre("Sucursal 1")
                .HorarioApertura(LocalTime.of(8, 0))
                .HorarioCierre(LocalTime.of(19, 0))
                .domicilio(sanMartin)
                .build();

        Sucursal sucursal2 = Sucursal.builder()
                .Nombre("Sucursal 2")
                .HorarioApertura(LocalTime.of(8, 0))
                .HorarioApertura(LocalTime.of(19, 0))
                .domicilio(aristides)
                .build();

        Sucursal sucursal3 = Sucursal.builder()
                .Nombre("Sucursal 3")
                .HorarioApertura(LocalTime.of(8, 0))
                .HorarioCierre(LocalTime.of(19, 0))
                .domicilio(sarmiento)
                .build();

        Sucursal sucursal4 = Sucursal.builder()
                .Nombre("Sucursal 4")
                .HorarioApertura(LocalTime.of(8, 0))
                .HorarioCierre(LocalTime.of(19, 0))
                .domicilio(belgrano)
                .build();

        Empresa empresa1 = Empresa.builder()
                .Id(1L)
                .Nombre("Restaurante 1")
                .cuit(2345)
                .Logo("Empresa 1")
                .RazonSocial("Razon Social 1")
                .sucursales(new HashSet<>(Set.of(sucursal1, sucursal2)))
                .build();

        sucursal1.setEmpresa(empresa1);
        sucursal2.setEmpresa(empresa1);

        Empresa empresa2 = Empresa.builder()
                .Id(2L)
                .Nombre("Restaurante 2")
                .cuit(6789)
                .Logo("Empresa 2")
                .RazonSocial("Razon Social 2")
                .sucursales(new HashSet<>(Set.of(sucursal3, sucursal4)))
                .build();

        sucursal3.setEmpresa(empresa2);
        sucursal4.setEmpresa(empresa2);

        empresaRepository.save(empresa1);
        empresaRepository.save(empresa2);

        //traza2
        // Inicializar repositorios
        InMemoryRepository<Categoria> categoriaRepository = new InMemoryRepository<>();
        InMemoryRepository<ArticuloInsumo> articuloInsumoRepository = new InMemoryRepository<>();
        InMemoryRepository<ArticuloManufacturado> articuloManufacturadoRepository = new InMemoryRepository<>();
        InMemoryRepository<UnidadMedida> unidadMedidaRepository = new InMemoryRepository<>();

        // Crear categorías
        Categoria pizzas = Categoria.builder().denominacion("Pizzas").esInsumo(false).build();
        Categoria sandwiches = Categoria.builder().denominacion("Sandwiches").esInsumo(false).build();
        Categoria bebidas = Categoria.builder().denominacion("Bebidas").esInsumo(false).build();
        Categoria insumos = Categoria.builder().denominacion("Insumos").esInsumo(true).build();

        categoriaRepository.save(pizzas);
        categoriaRepository.save(sandwiches);
        categoriaRepository.save(bebidas);
        categoriaRepository.save(insumos);

        // Crear unidades de medida
        UnidadMedida kg = UnidadMedida.builder().denominacion("Kg").build();
        UnidadMedida litro = UnidadMedida.builder().denominacion("Litro").build();
        UnidadMedida gramos = UnidadMedida.builder().denominacion("Gramos").build();

        unidadMedidaRepository.save(kg);
        unidadMedidaRepository.save(litro);
        unidadMedidaRepository.save(gramos);

        // Crear artículos insumos
        ArticuloInsumo sal = ArticuloInsumo.builder()
                .denominacion("Sal")
                .precioCompra(1.0)
                .stockActual(100)
                .stockMinimo(10)
                .stockMaximo(200)
                .esParaElaborar(true)
                .unidadMedida(gramos)
                .categoria(insumos)
                .build();

        ArticuloInsumo harina = ArticuloInsumo.builder()
                .denominacion("Harina")
                .precioCompra(0.5)
                .stockActual(50)
                .stockMinimo(5)
                .stockMaximo(100)
                .esParaElaborar(true)
                .unidadMedida(kg)
                .categoria(insumos)
                .build();

        ArticuloInsumo aceite = ArticuloInsumo.builder()
                .denominacion("Aceite")
                .precioCompra(3.0)
                .stockActual(30)
                .stockMinimo(3)
                .stockMaximo(60)
                .esParaElaborar(true)
                .unidadMedida(litro)
                .categoria(insumos)
                .build();

        ArticuloInsumo carne = ArticuloInsumo.builder()
                .denominacion("Carne")
                .precioCompra(5.0)
                .stockActual(20)
                .stockMinimo(2)
                .stockMaximo(40)
                .esParaElaborar(true)
                .unidadMedida(kg)
                .categoria(insumos)
                .build();

        articuloInsumoRepository.save(sal);
        articuloInsumoRepository.save(harina);
        articuloInsumoRepository.save(aceite);
        articuloInsumoRepository.save(carne);

        // Crear imágenes para los artículos
        ImagenArticulo img1 = ImagenArticulo.builder().name("PizzaHawaiana1").url("http://example.com/pizza1").build();
        ImagenArticulo img2 = ImagenArticulo.builder().name("PizzaHawaiana2").url("http://example.com/pizza2").build();
        ImagenArticulo img3 = ImagenArticulo.builder().name("PizzaHawaiana3").url("http://example.com/pizza3").build();
        ImagenArticulo img4 = ImagenArticulo.builder().name("LomoCompletoLomo1").url("http://example.com/lomo1").build();
        ImagenArticulo img5 = ImagenArticulo.builder().name("LomoCompletoLomo2").url("http://example.com/lomo2").build();
        ImagenArticulo img6 = ImagenArticulo.builder().name("LomoCompletoLomo3").url("http://example.com/lomo3").build();

        // Crear detalles de artículos manufacturados
        ArticuloManufacturadoDetalle detalle1PizzaHawaina = ArticuloManufacturadoDetalle.builder()
                .cantidad(1)
                .articuloInsumo(sal)
                .build();

        ArticuloManufacturadoDetalle detalle2PizzaHawaina = ArticuloManufacturadoDetalle.builder()
                .cantidad(2)
                .articuloInsumo(harina)
                .build();

        ArticuloManufacturadoDetalle detalle3PizzaHawaina = ArticuloManufacturadoDetalle.builder()
                .cantidad(1)
                .articuloInsumo(aceite)
                .build();

        ArticuloManufacturadoDetalle detalle1LomoCompleto = ArticuloManufacturadoDetalle.builder()
                .cantidad(1)
                .articuloInsumo(sal)
                .build();

        ArticuloManufacturadoDetalle detalle2LomoCompleto = ArticuloManufacturadoDetalle.builder()
                .cantidad(1)
                .articuloInsumo(aceite)
                .build();

        ArticuloManufacturadoDetalle detalle3LomoCompleto = ArticuloManufacturadoDetalle.builder()
                .cantidad(2)
                .articuloInsumo(carne)
                .build();

        // Crear artículos manufacturados
        ArticuloManufacturado pizzaHawaina = ArticuloManufacturado.builder()
                .denominacion("Pizza Hawaina")
                .precioVenta(12.0)
                .descripcion("Pizza con piña y jamón")
                .tiempoEstimadoMinutos(20)
                .preparacion("Hornear por 20 minutos")
                .categoria(pizzas)
                .unidadMedida(kg)
                .imagenes(new HashSet<>(Set.of(img1, img2, img3)))
                .articuloManufacturadoDetalles(new HashSet<>(Set.of(detalle1PizzaHawaina, detalle2PizzaHawaina, detalle3PizzaHawaina)))
                .build();

        ArticuloManufacturado lomoCompleto = ArticuloManufacturado.builder()
                .denominacion("Lomo Completo")
                .precioVenta(15.0)
                .descripcion("Lomo completo con todos los ingredientes")
                .tiempoEstimadoMinutos(25)
                .preparacion("Cocinar a la parrilla por 25 minutos")
                .categoria(sandwiches)
                .unidadMedida(kg)
                .imagenes(new HashSet<>(Set.of(img4, img5, img6)))
                .articuloManufacturadoDetalles(new HashSet<>(Set.of(detalle1LomoCompleto, detalle2LomoCompleto, detalle3LomoCompleto)))
                .build();

        articuloManufacturadoRepository.save(pizzaHawaina);
        articuloManufacturadoRepository.save(lomoCompleto);

        //----------------------------------------------------------------------------------------------

        InMemoryRepository<SucursalArticulo> SucursalArticuloRepository = new InMemoryRepository<>();

        SucursalArticulo sucArt1 = SucursalArticulo.builder()
                .stock(50)
                .articulo(lomoCompleto)
                .sucursal(sucursal1)
                .precio(150.00)
                .build();

        SucursalArticulo sucArt2 = SucursalArticulo.builder()
                .stock(20)
                .articulo(pizzaHawaina)
                .sucursal(sucursal1)
                .precio(70.00)
                .build();

        SucursalArticulo sucArt3 = SucursalArticulo.builder()
                .stock(0)
                .articulo(lomoCompleto)
                .sucursal(sucursal2)
                .precio(200.00)
                .build();

        SucursalArticulo sucArt4 = SucursalArticulo.builder()
                .stock(70)
                .articulo(pizzaHawaina)
                .sucursal(sucursal2)
                .precio(100.00)
                .build();

        SucursalArticulo sucArt5 = SucursalArticulo.builder()
                .stock(50)
                .articulo(lomoCompleto)
                .sucursal(sucursal3)
                .precio(80.00)
                .build();

        SucursalArticulo sucArt6 = SucursalArticulo.builder()
                .stock(50)
                .articulo(pizzaHawaina)
                .sucursal(sucursal3)
                .precio(150.00)
                .build();

        SucursalArticulo sucArt7 = SucursalArticulo.builder()
                .stock(25)
                .articulo(lomoCompleto)
                .sucursal(sucursal4)
                .precio(100.00)
                .build();

        SucursalArticulo sucArt8 = SucursalArticulo.builder()
                .stock(25)
                .articulo(pizzaHawaina)
                .sucursal(sucursal4)
                .precio(150.00)
                .build();

        SucursalArticuloRepository.save(sucArt1);
        SucursalArticuloRepository.save(sucArt2);
        SucursalArticuloRepository.save(sucArt3);
        SucursalArticuloRepository.save(sucArt4);
        SucursalArticuloRepository.save(sucArt5);
        SucursalArticuloRepository.save(sucArt6);
        SucursalArticuloRepository.save(sucArt7);
        SucursalArticuloRepository.save(sucArt8);

        //Mostrar stock del articulo pizza hawaiana en cada sucursal
        System.out.println("\nStock del artículo: " + pizzaHawaina.getDenominacion()+ "\n");

        var sucArticulos = SucursalArticuloRepository.genericFindByField("articulo", pizzaHawaina);

        if (sucArticulos.isEmpty()) {
            System.out.println("No se encontró stock para este artículo.");
            return;
        }
        for (SucursalArticulo sa : sucArticulos) {
            System.out.println("Sucursal: " + sa.getSucursal().getNombre() +
                    " | Stock: " + sa.getStock() +
                    " | Precio: $" + sa.getPrecio());
    }
        // Buscar Scursales que tengan stock de lomo completo
        var sucArticulosLomo = SucursalArticuloRepository.genericFindByField("articulo", lomoCompleto);

        System.out.println("\nSucursales con stock de Lomo Completo:");

        for (SucursalArticulo sa : sucArticulosLomo) {
            if (sa.getStock() > 0) { // solo las que tengan stock
                System.out.println("-" + sa.getSucursal().getNombre());
            }
        }

    }
}