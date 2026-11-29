// Description: Java 25 interface for a SecSysGrp record declementation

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

package server.markhome.giai.v1_1.secure.secure;

import java.io.Serializable;
import java.math.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;

import server.markhome.giai.v1_1.secure.secureprotobj.*;

/**
 *	ISecureSecSysGrp persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface ISecureSecSysGrp
{
	public static final ISecurePubSchema.SecLevelEnum SECLEVEL_MIN_VALUE = ISecurePubSchema.SecLevelEnum.System;
	public static final ISecurePubSchema.SecLevelEnum SECLEVEL_MAX_VALUE = ISecurePubSchema.SecLevelEnum.TentRole;
	public static final String S_INIT_CREATED_BY = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 INIT_CREATED_BY = CFDbKeyHash256.fromHex(S_INIT_CREATED_BY);
	public static final String S_INIT_UPDATED_BY = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 INIT_UPDATED_BY = CFDbKeyHash256.fromHex(S_INIT_UPDATED_BY);
	public static final String S_SECSYSGRPID_INIT_VALUE = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 SECSYSGRPID_INIT_VALUE = CFDbKeyHash256.fromHex( S_SECSYSGRPID_INIT_VALUE );
	public static final String NAME_INIT_VALUE = new String( "" );
	public static final ISecurePubSchema.SecLevelEnum SECLEVEL_INIT_VALUE = ISecurePubSchema.ordinalToSecLevelEnum( 0 );
	public final static int CLASS_CODE = 0xa00e;
	public final static String S_CLASS_CODE = "a00e";

	public int getClassCode();

	public CFDbKeyHash256 getCreatedByUserId();

	public void setCreatedByUserId( CFDbKeyHash256 value );

	public LocalDateTime getCreatedAt();

	public void setCreatedAt( LocalDateTime value );

	public CFDbKeyHash256 getUpdatedByUserId();

	public void setUpdatedByUserId( CFDbKeyHash256 value );

	public LocalDateTime getUpdatedAt();

	public void setUpdatedAt( LocalDateTime value );

	public $implCommaIJavaOptAtomType$ getPKey();
	public void setPKey($implCommaIJavaOptAtomType$ requiredSecSysGrpId);
	public List<ISecureSecSysGrpInc> getOptionalComponentsIncByGrp();

	public List<ISecureSecSysGrpMemb> getOptionalChildrenMembByGrp();

	public ISecureSecSysRole getOptionalComponentsImplSysRole();

	public ICFKeyHash256 getRequiredSecSysGrpId();
	public void setRequiredSecSysGrpId( ICFKeyHash256 value );
	public int getRequiredRevision();
	public void setRequiredRevision( int value );

	public List<ISecureSecClusGrp> getOptionalComponentsImplClusGrp();

	public List<ISecureSecTentGrp> getOptionalComponentsImplTentGrp();

	public List<ISecureSecClusRole> getOptionalComponentsImplClusRole();

	public List<ISecureSecTentRole> getOptionalComponentsImplTentRole();

	public List<ISecureSecSysGrpInc> getOptionalChildrenSysGrpByName();

	public List<ISecureSecSysRoleEnables> getOptionalChildrenRoleByEnableName();

	public String getRequiredName();
	public void setRequiredName( String value );
	public ISecurePubSchema.SecLevelEnum getRequiredSecLevel();
	public void setRequiredSecLevel( ISecurePubSchema.SecLevelEnum value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( ISecureSecSysGrp src );

	public void setSecSysGrp( ISecureSecSysGrp src );

	public void set( ISecureSecSysGrpH src );

	public void setSecSysGrp( ISecureSecSysGrpH src );

	public void set( ISecureProtSecSysGrp src );

	public void setSecSysGrp( ISecureProtSecSysGrp src );

	public void set( ISecureProtSecSysGrpH src );

	public void setSecSysGrp( ISecureProtSecSysGrpH src );

	public void set( ISecurePubSecSysGrp src );

	public void setSecSysGrp( ISecurePubSecSysGrp src );

	public void set( ISecurePubSecSysGrpH src );

	public void setSecSysGrp( ISecurePubSecSysGrpH src );

	public String getXmlAttrFragment();

	public String toString();
}
