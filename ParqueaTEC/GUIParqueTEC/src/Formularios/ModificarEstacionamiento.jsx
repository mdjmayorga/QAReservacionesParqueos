import * as React from 'react';
import Button from '@mui/material/Button';
import TextField from '@mui/material/TextField';
import Grid from '@mui/material/Grid';
import Typography from '@mui/material/Typography';
import Container from '@mui/material/Container';
import Paper from '@mui/material/Paper';
import { styled } from '@mui/material/styles';
import { Divider } from '@mui/material';
import NuevoEstacionamiento from './NuevoEstacionamiento';


function newid()
{
    return (new Date().getTime())
}

export  function ModificarEstacionamiento ()
{ 
    const [formestacionamiento,setform] = React.useState(<NuevoEstacionamiento key={newid()} label="Actualizar" datos={null}/>)
    const buscar = () =>{
        var dato ={
            "nombre": "asd",
            "ubicacion": "asd",
            "tipo": 1,
            "espacios": [
              {
                "tipo": 1,
                "cantidad": 1,
                "rotulacion": "wqeqwe"
              },
              {
                "tipo": 3,
                "cantidad": "4",
                "rotulacion": "23423"
              }
            ],
            "horarios": [
              {
                "dia": 1,
                "horainicio": "06:04",
                "horafinal": "06:54"
              },
              {
                "dia": 5,
                "horainicio": "23:04",
                "horafinal": "04:04"
              },
              {
                "dia": 7,
                "horainicio": "04:23",
                "horafinal": "17:30"
              }
            ]}
            console.log("s")
            setform(<NuevoEstacionamiento key={newid()} label="Actualizar" datos={dato}/>)
    }    
    return( 
        <Paper>
            <Container  noValidate sx={{ mt: 3, paddingBottom:3}}>
                <Typography
                      component="h3"
                      variant="h"
                      color="inherit"
                      align='center'
                      noWrap
                      sx={{ flexGrow: 1, paddingTop: 3}}>
                     Modificar Estacionamiento
                </Typography>
                <Grid container spacing={2} sx={{ mt: 1 }}>
                    <Grid item xs={12} sm={6}>
                        <TextField
                            name="id"
                            required
                            fullWidth
                            id="id"
                            autoFocus
                            label="ID Parqueo"
                        />
                    </Grid>
                    <Grid item xs={12} sm={6} >
                        <Container sx={{display:"flex", justifyContent: 'left' }}>
                            <Button
                                onClick={buscar}
                                size='large'
                                variant="contained"
                                sx={{ mt: 1, mb: 3 }}
                                style={{borderRadius: 43}}>
                                    Buscar
                            </Button>
                        </Container>
                    </Grid>
                </Grid>
                <Divider sx={{ paddingBottom:2}} ></Divider>
                {formestacionamiento}

            </Container>
        </Paper>
    )
}

