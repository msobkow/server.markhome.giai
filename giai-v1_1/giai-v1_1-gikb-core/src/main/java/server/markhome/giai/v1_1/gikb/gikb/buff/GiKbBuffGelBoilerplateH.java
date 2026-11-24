// Description: Java 25 implementation of a GelBoilerplate history buffer object

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Fractal GiKb
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Guided Intelligence Architecture Implementation 1.1 Fractal GiKb.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is available under dual commercial
 *	license from Mark Stephen Sobkow, or under the terms of the GNU General Public License, Version 3
 *	or later with classpath exception.
 *	
 *	Yorkton Code Fractal GiKb is free software: you can redistribute it and/or
 *	modify it under the terms of the GNU General Public License as published by the Free
 *	Software Foundation, either version 3 of the License, or (at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 *	PARTICULAR PURPOSE express or implied unless required by Canadian Software Standards or
 *	International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation Fractal GiKb.  If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes,
 *	or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com
 */

package server.markhome.giai.v1_1.gikb.gikb.buff;

import java.lang.reflect.*;
import java.io.*;
import java.math.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;

public class GiKbBuffGelBoilerplateH extends GiKbBuffGelInstructionH
    implements IGiKbGelBoilerplateH
{

    public GiKbBuffGelBoilerplateH() {
            super();
    }

    @Override
    public int getClassCode() {
            return( IGiKbGelBoilerplate.CLASS_CODE );
    }

    @Override
    public boolean equals( Object obj ) {
        if (obj == null) {
            return( false );
        }
        else if (obj instanceof IGiKbGelBoilerplate) {
            IGiKbGelBoilerplate rhs = (IGiKbGelBoilerplate)obj;
        if (!super.equals(obj)) {
            return( false );
        }
            return( true );
        }
        else if (obj instanceof IGiKbGelBoilerplateH) {
			if (!super.equals(obj)) {
				return( false );
			}
            IGiKbGelBoilerplateH rhs = (IGiKbGelBoilerplateH)obj;
        if (!super.equals(obj)) {
            return( false );
        }
            return( true );
        }
        else if (obj instanceof IGiKbGelInstructionHPKey) {
			return( super.equals(obj) );
        }
        else {
			return( super.equals(obj) );
        }
    }
    
    @Override
    public int hashCode() {
        int hashCode = super.hashCode();
        return( hashCode & 0x7fffffff );
    }

    @Override
    public int compareTo( Object obj ) {
        int cmp;
        if (obj == null) {
            return( 1 );
        }
        else if (obj instanceof IGiKbGelBoilerplate) {
        cmp = super.compareTo(obj);
        if (cmp != 0) {
            return( cmp );
        }
        IGiKbGelBoilerplate rhs = (IGiKbGelBoilerplate)obj;
            return( 0 );
        }
        else if (obj instanceof IGiKbGelInstructionHPKey) {
        return( super.compareTo(obj) );
        }
        else if (obj instanceof IGiKbGelBoilerplateH) {
        cmp = super.compareTo(obj);
        if (cmp != 0) {
            return( cmp );
        }
        IGiKbGelBoilerplateH rhs = (IGiKbGelBoilerplateH)obj;
            return( 0 );
        }
        else {
        return( super.compareTo(obj) );
        }
    }
	@Override
    public void set( IGiKbGelInstruction src ) {
		if( src instanceof GiKbBuffGelBoilerplate ) {
			setGelBoilerplate( (GiKbBuffGelBoilerplate)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"src",
				src,
				"GiKbBuffGelBoilerplate" );
		}
    }

	@Override
    public void setGelBoilerplate( IGiKbGelBoilerplate src ) {
        super.setGelInstruction( src );
    }

	@Override
    public void set( IGiKbGelInstructionH src ) {
		if( src instanceof IGiKbGelBoilerplateH ) {
			setGelBoilerplate( (IGiKbGelBoilerplateH)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
					"set",
					"src",
					src,
					"IGiKbGelBoilerplateH" );
		}
    }

	@Override
    public void setGelBoilerplate( IGiKbGelBoilerplateH src ) {
        super.setGelInstruction( src );
    }

    public String getXmlAttrFragment() {
        String ret = super.getXmlAttrFragment() ;
        return( ret );
    }

    public String toString() {
        String ret = "<GiKbBuffGelBoilerplateH" + getXmlAttrFragment() + "/>";
        return( ret );
    }
}
