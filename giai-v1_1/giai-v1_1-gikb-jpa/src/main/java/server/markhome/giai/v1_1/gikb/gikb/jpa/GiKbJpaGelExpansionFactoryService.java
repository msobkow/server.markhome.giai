
// Description: Java 25 Factory service implementation for GelExpansion JPA objects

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

package server.markhome.giai.v1_1.gikb.gikb.jpa;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.giai.v1_1.gikb.gikb.*;

/*
 *	Java 25 Factory service implementation for GelExpansion JPA objects.
 */
public class GiKbJpaGelExpansionFactoryService
    implements IGiKbGelExpansionFactory
{
    public GiKbJpaGelExpansionFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelExpansion newRec() {
        IGiKbGelExpansion rec = new GiKbJpaGelExpansion();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelExpansion ensureRec(IGiKbGelExpansion rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbJpaGelExpansion) {
			return( (GiKbJpaGelExpansion)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IGiKbGelExpansion.CLASS_CODE: {
					GiKbJpaGelExpansion mapped = new GiKbJpaGelExpansion();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelExpansion",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelExpansion");
			}
		}
	}

    @Override
    public IGiKbGelExpansionH newHRec() {
        IGiKbGelExpansionH hrec = new GiKbJpaGelExpansionH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelExpansionH ensureHRec(IGiKbGelExpansionH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbJpaGelExpansionH) {
			return( (GiKbJpaGelExpansionH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IGiKbGelExpansion.CLASS_CODE: {
					GiKbJpaGelExpansionH mapped = new GiKbJpaGelExpansionH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelExpansion",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelExpansion");
			}
		}
	}
}
