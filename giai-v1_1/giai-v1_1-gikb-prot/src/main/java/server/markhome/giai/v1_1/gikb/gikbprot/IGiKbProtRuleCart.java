// Description: Java 25 protected interface for a RuleCart record implementation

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

package server.markhome.giai.v1_1.gikb.gikbprot;

import java.io.Serializable;
import java.math.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

/**
 *	IGiKbProtRuleCart persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbProtRuleCart
{
	public static final long TENANTID_MIN_VALUE = 0L;
	public static final long ID_MIN_VALUE = 0L;
	public static final long TENANTID_INIT_VALUE = 0L;
	public static final long ID_INIT_VALUE = 0L;
	public static final String NAME_INIT_VALUE = new String( "" );
	public final static int CLASS_CODE = 0xa925;
	public final static String S_CLASS_CODE = "a925";

	public int getClassCode();

	public IGiKbProtRuleCartPKey getPKey();
	public void setPKey(IGiKbProtRuleCartPKey pkey );
	public IGiKbProtTenant getRequiredContainerTenant();

	public void setRequiredContainerTenant(long argTenantId);


	public void setRequiredContainerTenant(IGiKbProtTenant argObj);

	public void setRequiredContainerTenant(IGiKbPubTenant argObj);

	public List<IGiKbProtGenItem> getOptionalComponentsRule();

	public long getRequiredTenantId();

	public void setRequiredTenantId(long value);

	public long getRequiredId();

	public void setRequiredId(long value);

	public int getRequiredRevision();
	public void setRequiredRevision( int value );

	public String getRequiredName();
	public void setRequiredName( String value );
	public String getOptionalDescr();
	public void setOptionalDescr( String value );
	public String getOptionalRevisionString();
	public void setOptionalRevisionString( String value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IGiKbProtRuleCart src );

	public void setRuleCart( IGiKbProtRuleCart src );

	public void set( IGiKbProtRuleCartH src );

	public void setRuleCart( IGiKbProtRuleCartH src );

	public void set( IGiKbPubRuleCart src );

	public void setRuleCart( IGiKbPubRuleCart src );

	public void set( IGiKbPubRuleCartH src );

	public void setRuleCart( IGiKbPubRuleCartH src );

	public String getXmlAttrFragment();

	public String toString();
}
