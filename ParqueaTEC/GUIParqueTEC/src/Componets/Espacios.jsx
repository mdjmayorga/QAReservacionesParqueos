import * as React from 'react';
import IconButton from '@mui/material/IconButton'
import { Container } from '@mui/material';
import LineaEspacios from '../Componets/LineaEspacios.jsx'
import AddCircleOutlinedIcon from '@mui/icons-material/AddCircleOutlineOutlined';
import RemoveCircleOutlinedIcon from '@mui/icons-material/RemoveCircleOutlineOutlined';
import Grid from '@mui/material/Grid';
import Typography from '@mui/material/Typography';

var datos =[]

function newid()
{
    return (new Date().getTime())
}

export function Espacios({tomadorDato,valoresiniciales}) {
           
    var lineasinicio =[]
    const [lineas, setlineas] = React.useState([]);  

    const addDatos = (info) =>{
        var data = info();       
        console.log(datos.length-1)
        console.log(data.indice)
        if(datos.length-1<data.indice)
        {datos.push(data)
            console.log("aqui")
        }
        else{datos[data.indice]= data}
    }
    
    const addComponent = () => {
        setlineas(lineas.concat(<LineaEspacios key={newid()} tomadorDato={addDatos} indice={datos.length}/>));
    }
    const revomeComponent = () => {
        setlineas(lineas.slice(0,-1));
        datos.pop()
    }
    
    const getData =() =>
    {
        return(datos)
    }

    React.useEffect(() => {
        datos=[]
        if(valoresiniciales!=null)
        {
            valoresiniciales.forEach(element => {
                console.log(element)
                lineasinicio.push(
                    <LineaEspacios 
                        key={" "+datos.length+""+element.tipo+""+newid()} 
                        tomadorDato={addDatos} 
                        datos={element} 
                        indice={datos.length}
                    />)                    
            });
            setlineas(lineasinicio)
        }
        else{addComponent()}
    },[])

    
    if(tomadorDato!=null){
        tomadorDato(getData);}
    
   
    return (
        <Container sx={{display:"flex" ,paddingBlockEnd:4}} >
            <Grid container spacing={1} >
                <Grid  item xs={12} >
                    <Typography
                        component="h3"
                        variant="h"
                        color="inherit"
                        align='center'
                        noWrap
                        sx={{ paddingTop: 3}}>
                        Espacios
                    </Typography>
                </Grid>  
                <Grid  item xs={11} >
                    {lineas.map((linea) => linea )} 
                </Grid>   
                <Grid  item xs={1} >
                    <IconButton onClick={addComponent} >
                        <AddCircleOutlinedIcon />
                    </IconButton>
                    <IconButton onClick={revomeComponent}>
                        <RemoveCircleOutlinedIcon />
                    </IconButton>
                </Grid>             
            </Grid>   
        </Container>
  );
}