import * as React from 'react';
import TextField from '@mui/material/TextField';
import Stack from '@mui/material/Stack';
import { Container } from '@mui/material';
import Grid from '@mui/material/Grid';
import ComboBox from './ComboBox';
import {dias} from '../Constans/Tipos'

export default function LineaHorarios({tomadorDato,datos,indice}) {

    const [cbdia,setcbdia] = React.useState(datos!=null ? datos.dia : 1);
    const [inicio,setinicio] = React.useState(datos!=null ? datos.horainicio : "07:30");
    const [final,setfinal] = React.useState(datos!=null ? datos.horafinal : "17:30");

    const getData =() => ({indice:indice,datos:{dia:cbdia, horainicio:inicio,horafinal:final}})
    
    if(tomadorDato!=null){tomadorDato(getData)}
    
    return (
        <Container>
                <Grid container spacing={1} sx={{ mt: 1 }}>
                    <Grid item xs={12} sm={12} md={4} >
                        <ComboBox 
                            label="Dias" 
                            elementos={dias} 
                            value={cbdia}
                            onChange={setcbdia}
                        />
                    </Grid>  
                    <Grid item xs={12} sm={6} md={4}  >
                        <TextField
                                id="time1"
                                label="Hora Incio"
                                type="time"
                                value={inicio}
                                onChange={(e) => setinicio(e.target.value)}
                                InputLabelProps={{
                                shrink: true,
                                }}
                                inputProps={{
                                step: 300, // 5 min
                                }}
                                //sx={{ width: 100 }}
                            />
                    </Grid>
                    <Grid item xs={12} sm={6} md={4} >
                        <Container>
                            <TextField
                                id="time2"
                                label="Hora Final"
                                type="time"
                                value={final}
                                onChange={(e) => setfinal(e.target.value)}
                                InputLabelProps={{
                                    shrink: true,
                                    }}
                                inputProps={{
                                    step: 300, 
                                    }}
                            />
                        </Container>
                    </Grid>
                </Grid>
        </Container>
  );
}