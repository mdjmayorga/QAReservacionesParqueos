import * as React from 'react';
import MenuItem from '@mui/material/MenuItem';
import Select from '@mui/material/Select';
import FormControl from '@mui/material/FormControl';
import InputLabel from '@mui/material/InputLabel';


export default function ComboBox({label,elementos,value,onChange,disabled})
{
    const handleItem = (e) => {
        e.preventDefault();
        onChange(e.target.value)
      }

    return (
        <React.Fragment>
            <FormControl fullWidth>
                <InputLabel id="label">{label}</InputLabel>
                <Select
                    disabled ={disabled}
                    key ={String(new Date().getTime(),"cb",label)}
                    labelId="label"
                    id={"cb"+label}
                    value={value}
                    label={label}
                    onChange={handleItem}
                    >
                    {elementos.map((value)=>(<MenuItem key ={String(new Date().getTime(),value.id,label)}value={value.id}>{value.label}</MenuItem>))}
                </Select>
            </FormControl>
        </React.Fragment>
    );
}