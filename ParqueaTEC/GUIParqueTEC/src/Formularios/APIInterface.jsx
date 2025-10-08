const peticionGet = async()=>{
    await axios.get(baseUrl)
    .then(
      response=> {
        setData(response.data);
        console.log(response.data);
      }
    )
  }

  const peticionPost=async()=>{
    await axios.post(baseUrl, ProductoSeleccionado)
    .then(response=>{
        
    }).catch(error=>{
      console.log(error);
    })
  }
  const peticionPut=async()=>{
    await axios.put(baseUrl+"/"+ProductoSeleccionado.id, ProductoSeleccionado)
    .then(response=>{
      var dataNueva= data;
      dataNueva.map(producto=>{
        if(producto.id===ProductoSeleccionado.id){
          producto.nombre=ProductoSeleccionado.nombre;
          producto.procedencia=ProductoSeleccionado.procedencia;
          producto.anos=ProductoSeleccionado.anos;
          producto.tipo_anejado=ProductoSeleccionado.tipo_anejado;
          producto.comida_relacionada=ProductoSeleccionado.comida_relacionada;
          producto.foto=ProductoSeleccionado.foto;
        }
      });
    }).catch(error=>{
      console.log(error);
    })
  }
  const peticionDelete=async()=>{
    await axios.delete(baseUrl+"/"+ProductoSeleccionado.id)
    .then(response=>{
      setData(data.filter(producto=>producto.id!==ProductoSeleccionado.id));
      abrirCerrarModalEliminar();
    }).catch(error=>{
      console.log(error);
    })
  }
