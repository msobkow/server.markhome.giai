// Description: Java 25 public interface for a ClearTopDep record implementation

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

package server.markhome.giai.v1_1.busmodel.busmodelpub;

import java.io.Serializable;
import java.math.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
//import server.markhome.giai.v1_1.busmodel.busmodelpub.*;

/**
 *	IBusModelPubClearTopDep persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IBusModelPubClearTopDep
	extends IBusModelPubClearDep
{
	public static final String S_TABLEID_INIT_VALUE = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 TABLEID_INIT_VALUE = CFDbKeyHash256.fromHex( S_TABLEID_INIT_VALUE );
	public static final String NAME_INIT_VALUE = new String( "" );
	public static final String S_PREVID_INIT_VALUE = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 PREVID_INIT_VALUE = CFDbKeyHash256.fromHex( S_PREVID_INIT_VALUE );
	public static final String S_NEXTID_INIT_VALUE = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 NEXTID_INIT_VALUE = CFDbKeyHash256.fromHex( S_NEXTID_INIT_VALUE );
	public final static int CLASS_CODE = 0xa818;
	public final static String S_CLASS_CODE = "a818";

	public IBusModelPubTable getRequiredContainerTable();

	public void setRequiredContainerTable(IBusModelPubTable argObj);
	public void setRequiredContainerTable(ICFKeyHash256 argTableId);

	public IBusModelPubClearTopDep getOptionalLookupPrev();

	public void setOptionalLookupPrev(IBusModelPubClearTopDep argObj);
	public void setOptionalLookupPrev(ICFKeyHash256 argPrevId);

	public IBusModelPubClearTopDep getOptionalLookupNext();

	public void setOptionalLookupNext(IBusModelPubClearTopDep argObj);
	public void setOptionalLookupNext(ICFKeyHash256 argNextId);

	public List<IBusModelPubClearSubDep1> getOptionalComponentsClearDep();

	public CFDbKeyHash256 getRequiredTableId();
	public void setRequiredTableId( CFDbKeyHash256 value );
	public String getRequiredName();
	public void setRequiredName( String value );
	public CFDbKeyHash256 getOptionalPrevId();
	public void setOptionalPrevId( CFDbKeyHash256 value );
	public CFDbKeyHash256 getOptionalNextId();
	public void setOptionalNextId( CFDbKeyHash256 value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IBusModelPubScope src );

	public void setClearTopDep( IBusModelPubClearTopDep src );

	public void set( IBusModelPubScopeH src );

	public void setClearTopDep( IBusModelPubClearTopDepH src );

	public String getXmlAttrFragment();

	public String toString();
}
