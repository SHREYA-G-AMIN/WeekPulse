import React from 'react';
import {Link} from 'react-router-dom';
const Navbar=()=>{
    return(
        <div style={{padding:'10px',background:'#eee'}}>
            <Link to="/dashboard">Dashboard</Link>|{""}
            <Link to="/create-plan">Create Weekly Plan</Link>

        </div>
    );
};
export default Navbar;