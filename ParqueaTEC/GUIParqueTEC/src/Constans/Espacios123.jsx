import * as React from 'react';
import IconButton from '@mui/material/IconButton'
import { Container } from '@mui/material';
import LineaHorarios from '../Componets/LineaHorarios.jsx'
import AddCircleOutlinedIcon from '@mui/icons-material/AddCircleOutlineOutlined';
import RemoveCircleOutlinedIcon from '@mui/icons-material/RemoveCircleOutlineOutlined';
import Grid from '@mui/material/Grid';
import Typography from '@mui/material/Typography';
import { DataGrid } from '@mui/x-data-grid';
import TextField from '@mui/material/TextField';
import Autocomplete from '@mui/material/Autocomplete';
import {tipoespacios} from '../Constans/Tipos'



export function Espacios() {
    const columns = [
        { field: 'rotulacion', headerName: 'Rotulacion', width: 120  },
        { field: 'tipo', headerName: 'Tipo', width: 120 }
      ];
    const [lineas, setlineas] = React.useState([]);
    
    const [id, setId] = React.useState(0);

    const addComponent = (rot,tip) => {
        setId(id+1)
        console.log(id)
        setlineas(lineas.concat({ id: id,  rotulacion: rot, tipo: tip}));}

    const revomeComponent = () => {
        if(id>0)
        {
            setId(id-1)
        }
        console.log(id)
        setlineas(lineas.slice(0,-1));}
    const agregarEspacio = (event) => {
            event.preventDefault();
            const data = new FormData(event.currentTarget);
            addComponent(data.get('nombre') ,data.get('espacio'))
            console.log({
              espacio: data.get('espacio'),
              rotulo: data.get('nombre'),
            });
        };
    
    return (
        <Container sx={{display:"flex" }} >
            <Grid container spacing={2} >
                <Grid  item xs={12} >
                    <Typography
                        component="h3"
                        variant="h"
                        color="inherit"
                        align='center'
                        noWrap
                        sx={{ flexGrow: 1, paddingTop: 3}}>
                        Espacios
                    </Typography>
                </Grid>  
                <Grid container spacing={2} component="form" noValidate onSubmit={agregarEspacio} sx={{ mt: 3 , marginBottom:2 }}>
                    <Grid item xs={12} sm={5}>
                        <TextField
                            name="nombre"
                            required
                            fullWidth
                            id="nombre"
                            label="Rotulacion"
                            autoFocus
                        />
                    </Grid>
                    <Grid item xs={12} sm={5}>
                        <Autocomplete
                            disablePortal
                            id="auespacio"
                            name="auespacio"
                            options={tipoespacios}
                            renderInput={(params) => 
                                <TextField {...params} 
                                    name="espacio" 
                                    id="espacio" 
                                    label="Tipo Espacio" />
                                }
                        />
                    </Grid>
                    <Grid  item xs={1} sx={{ mt: -2}}>
                        <IconButton type="submit" >
                            <AddCircleOutlinedIcon />
                        </IconButton>
                        <IconButton onClick={revomeComponent}>
                            <RemoveCircleOutlinedIcon />
                        </IconButton>
                    </Grid> 
                </Grid>
                <Container  sx={{display:"flex", justifyContent: "center"}} >
                    <DataGrid style={{height: 250, maxWidth: 250 }}
                        rows={lineas}
                        columns={columns}
                        pageSize={5}
                        rowsPerPageOptions={[5]}
                        disableSelectionOnClick
                    />
                </Container>
    
            </Grid>   
           
        </Container>
  );
}


import axios from "axios";