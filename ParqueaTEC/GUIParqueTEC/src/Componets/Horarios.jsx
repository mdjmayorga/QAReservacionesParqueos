import * as React from 'react';
import IconButton from '@mui/material/IconButton'
import { Container } from '@mui/material';
import LineaHorarios from '../Componets/LineaHorarios.jsx'
import AddCircleOutlinedIcon from '@mui/icons-material/AddCircleOutlineOutlined';
import RemoveCircleOutlinedIcon from '@mui/icons-material/RemoveCircleOutlineOutlined';
import Grid from '@mui/material/Grid';
import Typography from '@mui/material/Typography';

var datos =[]

function newid()
{
    return (new Date().getTime())
}

export function Horarios({tomadorDato,valoresiniciales}) {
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
    const getData =() => {console.log(datos.datos); return(datos.datos)}

    const addComponent = () => {
        setlineas(lineas.concat(<LineaHorarios key={newid()} tomadorDato={addDatos} indice={datos.length}/>));}
    
        const revomeComponent = () => {
        setlineas(lineas.slice(0,-1));
        datos.pop()
    }

    React.useEffect(() => {
        datos=[]
        if(valoresiniciales!=null)
        {
            valoresiniciales.forEach(element => {
                console.log(element)
                lineasinicio.push(
                    <LineaHorarios 
                        key={datos.length+" "+element.dia+""+newid()} 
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
            <Grid container spacing={2} >
                <Grid  item xs={12} >
                    <Typography
                        component="h3"
                        variant="h"
                        color="inherit"
                        align='center'
                        noWrap
                        sx={{ flexGrow: 1, paddingTop: 3}}>
                        Horario
                    </Typography>
                </Grid>  
                <Grid  item xs={10} >
                    {lineas.map((linea) => linea )} 
                </Grid>   
                <Grid  item xs={1} sx={{ mt: 1}}>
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