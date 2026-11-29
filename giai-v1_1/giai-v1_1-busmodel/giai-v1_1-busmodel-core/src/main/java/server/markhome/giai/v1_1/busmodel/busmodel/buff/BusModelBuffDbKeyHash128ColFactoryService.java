
// Description: Java 25 Factory service implementation for DbKeyHash128Col buffers

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Yorkton Code Fractal Business Model.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	is available under dual commercial license from Mark Stephen Sobkow, or under the terms
 *	of the GNU General Public License, Version 3 or later with classpath exception.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	free software: you can redistribute it and/or modify it under the terms of the GNU General
 *	Public License as published by the Free Software Foundation, either version 3 of the License, or
 *	(at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even
 *	the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or
 *	implied unless required by Canadian Software Standards or International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model.
 *	If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate
 *	it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mark.sobkow@gmail.com
 *	
 */

package server.markhome.giai.v1_1.busmodel.busmodel.buff;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.busmodel.busmodelpub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelprot.*;
import server.markhome.giai.v1_1.busmodel.busmodelprotobj.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;
import server.markhome.giai.v1_1.busmodel.busmodelobj.*;

/*
 *	Java 25 Factory service implementation for DbKeyHash128Col buffers.
 */
@Service("busmodel11BuffDbKeyHash128ColFactoryService")
public class BusModelBuffDbKeyHash128ColFactoryService
	implements IBusModelDbKeyHash128ColFactory
{
	public BusModelBuffDbKeyHash128ColFactoryService() {
	}

	@Override
	public IBusModelDbKeyHash128ColByTableIdxKey newByTableIdxKey() {
		IBusModelDbKeyHash128ColByTableIdxKey key =
			new BusModelBuffDbKeyHash128ColByTableIdxKey();
		return( key );
	}

	public BusModelBuffDbKeyHash128ColByTableIdxKey ensureByTableIdxKey(IBusModelDbKeyHash128ColByTableIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffDbKeyHash128ColByTableIdxKey) {
			return( (BusModelBuffDbKeyHash128ColByTableIdxKey)key );
		}
		else {
			BusModelBuffDbKeyHash128ColByTableIdxKey mapped = new BusModelBuffDbKeyHash128ColByTableIdxKey();
			mapped.setRequiredTableId( key.getRequiredTableId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelDbKeyHash128Col newRec() {
		IBusModelDbKeyHash128Col rec =
			new BusModelBuffDbKeyHash128Col();
		return( rec );
	}

	public BusModelBuffDbKeyHash128Col ensureRec(IBusModelDbKeyHash128Col rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelBuffDbKeyHash128Col) {
			return ((BusModelBuffDbKeyHash128Col)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IBusModelDbKeyHash128Col.CLASS_CODE: {
					BusModelBuffDbKeyHash128Col mapped = new BusModelBuffDbKeyHash128Col();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelDbKeyHash128Col",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelDbKeyHash128Col");
			}
		}
	}

	@Override
	public IBusModelDbKeyHash128ColH newHRec() {
		IBusModelDbKeyHash128ColH hrec =
			new BusModelBuffDbKeyHash128ColH();
		return( hrec );
	}

	public BusModelBuffDbKeyHash128ColH ensureHRec(IBusModelDbKeyHash128ColH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelBuffDbKeyHash128ColH) {
			return ((BusModelBuffDbKeyHash128ColH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IBusModelDbKeyHash128Col.CLASS_CODE: {
					BusModelBuffDbKeyHash128ColH mapped = new BusModelBuffDbKeyHash128ColH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelDbKeyHash128Col",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelDbKeyHash128Col");
			}
		}
	}
}
