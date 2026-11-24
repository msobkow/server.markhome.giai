// Description: Java 25 implementation of a SecGroup buffer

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

public class GiKbBuffSecGroup
	implements IGiKbSecGroup, Comparable<Object>, Serializable
{
	protected IGiKbSecGroupPKey pkey = new GiKbBuffSecGroupPKey();
	protected int requiredRevision;
	protected CFDbKeyHash256 createdByUserId = CFDbKeyHash256.fromHex(IGiKbPubSecUser.S_INIT_CREATED_BY);
	protected CFDbKeyHash256 createdBySessionId = CFDbKeyHash256.fromHex(IGiKbPubSecSession.S_SECSESSIONID_INIT_VALUE);
	protected LocalDateTime createdAt = LocalDateTime.now();
	protected CFDbKeyHash256 updatedByUserId = CFDbKeyHash256.fromHex(IGiKbPubSecUser.S_INIT_UPDATED_BY);
	protected CFDbKeyHash256 updatedBySessionId = CFDbKeyHash256.fromHex(IGiKbPubSecSession.S_SECSESSIONID_INIT_VALUE);
	protected LocalDateTime updatedAt = LocalDateTime.now();
	protected String requiredName;
	protected boolean requiredIsVisible;

	public GiKbBuffSecGroup() {
		pkey = new GiKbBuffSecGroupPKey();
		requiredName = IGiKbPubSecGroup.NAME_INIT_VALUE;
		requiredIsVisible = IGiKbPubSecGroup.ISVISIBLE_INIT_VALUE;
	}

	@Override
	public IGiKbSecGroupPKey getPKey() {
		return(pkey);
	}

	@Override
	public void setPKey(IGiKbSecGroupPKey pkey ) {
		if (pkey == null) {
			throw new CFNullArgumentException(getClass(), "setPKey", 1, "pkey");
		}
		else {
			this.pkey = pkey;
		}
	}

	@Override
	public long getRequiredClusterId() {
		return(getPKey().getRequiredClusterId());
	}

	@Override
	public void setRequiredClusterId( long value ) {
		if( value < IGiKbPubSecGroup.CLUSTERID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredClusterId",
				1,
				"value",
				value,
				IGiKbPubSecGroup.CLUSTERID_MIN_VALUE );
		}
		getPKey().setRequiredClusterId(value);
	}

	@Override
	public int getRequiredSecGroupId() {
		return(getPKey().getRequiredSecGroupId());
	}

	@Override
	public void setRequiredSecGroupId( int value ) {
		if( value < IGiKbPubSecGroup.SECGROUPID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredSecGroupId",
				1,
				"value",
				value,
				IGiKbPubSecGroup.SECGROUPID_MIN_VALUE );
		}
		getPKey().setRequiredSecGroupId(value);
	}

	@Override
	public IGiKbCluster getRequiredContainerCluster() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredContainerCluster", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbClusterTable targetTable = targetBackingGiKb.getTableCluster();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredContainerCluster", 0, "IGiKbSchema.getBackingGiKb().getTableCluster()");
		}
		IGiKbCluster targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredClusterId());
		return(targetRec);
	}

	@Override
	public IGiKbCluster getRequiredContainerCluster() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredContainerCluster", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbClusterTable targetTable = targetBackingGiKb.getTableCluster();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredContainerCluster", 0, "IGiKbSchema.getBackingGiKb().getTableCluster()");
		}
		IGiKbCluster targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredClusterId());
		return(targetRec);
	}

	@Override
	public IGiKbCluster getRequiredContainerCluster() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredContainerCluster", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbClusterTable targetTable = targetBackingGiKb.getTableCluster();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredContainerCluster", 0, "IGiKbSchema.getBackingGiKb().getTableCluster()");
		}
		IGiKbPubCluster targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredClusterId());
		return(targetRec);
	}

	@Override
	public void setRequiredContainerCluster(IGiKbCluster argObj) {
		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setContainerCluster", 1, "argObj");
		}
		else {
			setRequiredClusterId(argObj.getRequiredId());
		}
	}

	@Override
	public void setRequiredContainerCluster(IGiKbProtCluster argObj) {
		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setContainerCluster", 1, "argObj");
		}
		else {
			setRequiredClusterId(argObj.getRequiredId());
		}
	}

	@Override
	public void setRequiredContainerCluster(IGiKbPubCluster argObj) {
		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setContainerCluster", 1, "argObj");
		}
		else {
			setRequiredClusterId(argObj.getRequiredId());
		}
	}

	@Override
	public List<IGiKbSecGrpInc> getOptionalComponentsInclude() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsInclude", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbSecGrpIncTable targetTable = targetBackingGiKb.getTableSecGrpInc();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsInclude", 0, "IGiKbSchema.getBackingGiKb().getTableSecGrpInc()");
		}
		IGiKbSecGrpInc[] targetArr = targetTable.readDerivedByGroupIdx(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredClusterId(), getRequiredSecGroupId());
		if( targetArr != null ) {
			List<IGiKbSecGrpInc> results = new ArrayList<>(targetArr.length);
			for (int idx = 0; idx < targetArr.length; idx++) {
				results.add(targetArr[idx]);
			}
			return( results );
		}
		else {
			List<IGiKbSecGrpInc> results = new ArrayList<>();
			return( results );
		}
	}

	@Override
	public List<IGiKbSecGrpInc> getOptionalComponentsInclude() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsInclude", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbSecGrpIncTable targetTable = targetBackingGiKb.getTableSecGrpInc();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsInclude", 0, "IGiKbSchema.getBackingGiKb().getTableSecGrpInc()");
		}
		IGiKbSecGrpInc[] targetArr = targetTable.readDerivedByGroupIdx(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredClusterId(), getRequiredSecGroupId());
		if( targetArr != null ) {
			List<IGiKbSecGrpInc> results = new ArrayList<>(targetArr.length);
			for (int idx = 0; idx < targetArr.length; idx++) {
				results.add(targetArr[idx]);
			}
			return( results );
		}
		else {
			List<IGiKbSecGrpInc> results = new ArrayList<>();
			return( results );
		}
	}

	@Override
	public List<IGiKbSecGrpInc> getOptionalComponentsInclude() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsInclude", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbSecGrpIncTable targetTable = targetBackingGiKb.getTableSecGrpInc();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsInclude", 0, "IGiKbSchema.getBackingGiKb().getTableSecGrpInc()");
		}
		IGiKbPubSecGrpInc[] targetArr = targetTable.readDerivedByGroupIdx(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredClusterId(), getRequiredSecGroupId());
		if( targetArr != null ) {
			List<IGiKbPubSecGrpInc> results = new ArrayList<>(targetArr.length);
			for (int idx = 0; idx < targetArr.length; idx++) {
				results.add(targetArr[idx]);
			}
			return( results );
		}
		else {
			List<IGiKbPubSecGrpInc> results = new ArrayList<>();
			return( results );
		}
	}

	@Override
	public List<IGiKbSecGrpMemb> getOptionalComponentsMember() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsMember", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbSecGrpMembTable targetTable = targetBackingGiKb.getTableSecGrpMemb();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsMember", 0, "IGiKbSchema.getBackingGiKb().getTableSecGrpMemb()");
		}
		IGiKbSecGrpMemb[] targetArr = targetTable.readDerivedByGroupIdx(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredClusterId(), getRequiredSecGroupId());
		if( targetArr != null ) {
			List<IGiKbSecGrpMemb> results = new ArrayList<>(targetArr.length);
			for (int idx = 0; idx < targetArr.length; idx++) {
				results.add(targetArr[idx]);
			}
			return( results );
		}
		else {
			List<IGiKbSecGrpMemb> results = new ArrayList<>();
			return( results );
		}
	}

	@Override
	public List<IGiKbSecGrpMemb> getOptionalComponentsMember() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsMember", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbSecGrpMembTable targetTable = targetBackingGiKb.getTableSecGrpMemb();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsMember", 0, "IGiKbSchema.getBackingGiKb().getTableSecGrpMemb()");
		}
		IGiKbSecGrpMemb[] targetArr = targetTable.readDerivedByGroupIdx(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredClusterId(), getRequiredSecGroupId());
		if( targetArr != null ) {
			List<IGiKbSecGrpMemb> results = new ArrayList<>(targetArr.length);
			for (int idx = 0; idx < targetArr.length; idx++) {
				results.add(targetArr[idx]);
			}
			return( results );
		}
		else {
			List<IGiKbSecGrpMemb> results = new ArrayList<>();
			return( results );
		}
	}

	@Override
	public List<IGiKbSecGrpMemb> getOptionalComponentsMember() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsMember", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbSecGrpMembTable targetTable = targetBackingGiKb.getTableSecGrpMemb();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsMember", 0, "IGiKbSchema.getBackingGiKb().getTableSecGrpMemb()");
		}
		IGiKbPubSecGrpMemb[] targetArr = targetTable.readDerivedByGroupIdx(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredClusterId(), getRequiredSecGroupId());
		if( targetArr != null ) {
			List<IGiKbPubSecGrpMemb> results = new ArrayList<>(targetArr.length);
			for (int idx = 0; idx < targetArr.length; idx++) {
				results.add(targetArr[idx]);
			}
			return( results );
		}
		else {
			List<IGiKbPubSecGrpMemb> results = new ArrayList<>();
			return( results );
		}
	}

	@Override
	public List<IGiKbSecGrpInc> getRequiredChildrenIncByGroup() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredChildrenIncByGroup", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbSecGrpIncTable targetTable = targetBackingGiKb.getTableSecGrpInc();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredChildrenIncByGroup", 0, "IGiKbSchema.getBackingGiKb().getTableSecGrpInc()");
		}
		IGiKbSecGrpInc[] targetArr = targetTable.readDerivedByIncludeIdx(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredClusterId(), getRequiredSecGroupId());
		if( targetArr != null ) {
			List<IGiKbSecGrpInc> results = new ArrayList<>(targetArr.length);
			for (int idx = 0; idx < targetArr.length; idx++) {
				results.add(targetArr[idx]);
			}
			return( results );
		}
		else {
			List<IGiKbSecGrpInc> results = new ArrayList<>();
			return( results );
		}
	}

	@Override
	public List<IGiKbSecGrpInc> getRequiredChildrenIncByGroup() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredChildrenIncByGroup", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbSecGrpIncTable targetTable = targetBackingGiKb.getTableSecGrpInc();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredChildrenIncByGroup", 0, "IGiKbSchema.getBackingGiKb().getTableSecGrpInc()");
		}
		IGiKbSecGrpInc[] targetArr = targetTable.readDerivedByIncludeIdx(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredClusterId(), getRequiredSecGroupId());
		if( targetArr != null ) {
			List<IGiKbSecGrpInc> results = new ArrayList<>(targetArr.length);
			for (int idx = 0; idx < targetArr.length; idx++) {
				results.add(targetArr[idx]);
			}
			return( results );
		}
		else {
			List<IGiKbSecGrpInc> results = new ArrayList<>();
			return( results );
		}
	}

	@Override
	public List<IGiKbSecGrpInc> getRequiredChildrenIncByGroup() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredChildrenIncByGroup", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbSecGrpIncTable targetTable = targetBackingGiKb.getTableSecGrpInc();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredChildrenIncByGroup", 0, "IGiKbSchema.getBackingGiKb().getTableSecGrpInc()");
		}
		IGiKbPubSecGrpInc[] targetArr = targetTable.readDerivedByIncludeIdx(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredClusterId(), getRequiredSecGroupId());
		if( targetArr != null ) {
			List<IGiKbPubSecGrpInc> results = new ArrayList<>(targetArr.length);
			for (int idx = 0; idx < targetArr.length; idx++) {
				results.add(targetArr[idx]);
			}
			return( results );
		}
		else {
			List<IGiKbPubSecGrpInc> results = new ArrayList<>();
			return( results );
		}
	}

	@Override
	public List<IGiKbSecGroupForm> getOptionalComponentsForm() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsForm", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbSecGroupFormTable targetTable = targetBackingGiKb.getTableSecGroupForm();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsForm", 0, "IGiKbSchema.getBackingGiKb().getTableSecGroupForm()");
		}
		IGiKbSecGroupForm[] targetArr = targetTable.readDerivedByGroupIdx(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredClusterId(), getRequiredSecGroupId());
		if( targetArr != null ) {
			List<IGiKbSecGroupForm> results = new ArrayList<>(targetArr.length);
			for (int idx = 0; idx < targetArr.length; idx++) {
				results.add(targetArr[idx]);
			}
			return( results );
		}
		else {
			List<IGiKbSecGroupForm> results = new ArrayList<>();
			return( results );
		}
	}

	@Override
	public List<IGiKbSecGroupForm> getOptionalComponentsForm() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsForm", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbSecGroupFormTable targetTable = targetBackingGiKb.getTableSecGroupForm();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsForm", 0, "IGiKbSchema.getBackingGiKb().getTableSecGroupForm()");
		}
		IGiKbSecGroupForm[] targetArr = targetTable.readDerivedByGroupIdx(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredClusterId(), getRequiredSecGroupId());
		if( targetArr != null ) {
			List<IGiKbSecGroupForm> results = new ArrayList<>(targetArr.length);
			for (int idx = 0; idx < targetArr.length; idx++) {
				results.add(targetArr[idx]);
			}
			return( results );
		}
		else {
			List<IGiKbSecGroupForm> results = new ArrayList<>();
			return( results );
		}
	}

	@Override
	public List<IGiKbSecGroupForm> getOptionalComponentsForm() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsForm", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbSecGroupFormTable targetTable = targetBackingGiKb.getTableSecGroupForm();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsForm", 0, "IGiKbSchema.getBackingGiKb().getTableSecGroupForm()");
		}
		IGiKbPubSecGroupForm[] targetArr = targetTable.readDerivedByGroupIdx(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredClusterId(), getRequiredSecGroupId());
		if( targetArr != null ) {
			List<IGiKbPubSecGroupForm> results = new ArrayList<>(targetArr.length);
			for (int idx = 0; idx < targetArr.length; idx++) {
				results.add(targetArr[idx]);
			}
			return( results );
		}
		else {
			List<IGiKbPubSecGroupForm> results = new ArrayList<>();
			return( results );
		}
	}

	@Override
	public CFDbKeyHash256 getCreatedByUserId() {
		return( createdByUserId );
	}

	@Override
	public void setCreatedByUserId( CFDbKeyHash256 value ) {
		createdByUserId = value;
	}

	@Override
	public LocalDateTime getCreatedAt() {
		return( createdAt );
	}

	@Override
	public void setCreatedAt( LocalDateTime value ) {
		createdAt = value;
	}

	@Override
	public CFDbKeyHash256 getUpdatedByUserId() {
		return( updatedByUserId );
	}

	@Override
	public void setUpdatedByUserId( CFDbKeyHash256 value ) {
		updatedByUserId = value;
	}

	@Override
	public LocalDateTime getUpdatedAt() {
		return( updatedAt );
	}

	@Override
	public void setUpdatedAt( LocalDateTime value ) {
		updatedAt = value;
	}

	@Override
	public int getRequiredRevision() {
		return( requiredRevision );
	}

	@Override
	public void setRequiredRevision( int value ) {
		requiredRevision = value;
	}

	@Override
	public int getClassCode() {
		return( IGiKbSecGroup.CLASS_CODE );
	}

	@Override
	public String getRequiredName() {
		return(requiredName);
	}

	public void setRequiredName( String value ) {
		if( value == null ) {
			throw new CFNullArgumentException( getClass(),
				"setRequiredName",
				1,
				"value" );
		}
		else if( value.length() > 64 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredName",
				1,
				"value.length()",
				value.length(),
				64 );
		}
		requiredName = value;
	}

	@Override
	public boolean getRequiredIsVisible() {
		return(requiredIsVisible);
	}

	public void setRequiredIsVisible( boolean value ) {
		requiredIsVisible = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if( obj == null ) {
			return( false );
		}
		else if( obj instanceof IGiKbSecGroup rhs ) {
			if( ! getCreatedByUserId().equals( rhs.getCreatedByUserId() ) ) {
				return( false );
			}
			if( ! getCreatedAt().equals( rhs.getCreatedAt() ) ) {
				return( false );
			}
			if( ! getUpdatedByUserId().equals( rhs.getUpdatedByUserId() ) ) {
				return( false );
			}
			if( ! getUpdatedAt().equals( rhs.getUpdatedAt() ) ) {
				return( false );
			}
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecGroupId() != rhs.getRequiredSecGroupId() ) {
				return( false );
			}
			if( getRequiredName() != null ) {
				if( rhs.getRequiredName() != null ) {
					if( ! getRequiredName().equals( rhs.getRequiredName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredName() != null ) {
					return( false );
				}
			}
			if( getRequiredIsVisible() != rhs.getRequiredIsVisible() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbSecGroupH rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecGroupId() != rhs.getRequiredSecGroupId() ) {
				return( false );
			}
			if( getRequiredName() != null ) {
				if( rhs.getRequiredName() != null ) {
					if( ! getRequiredName().equals( rhs.getRequiredName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredName() != null ) {
					return( false );
				}
			}
			if( getRequiredIsVisible() != rhs.getRequiredIsVisible() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbSecGroupHPKey ) {
			IGiKbSecGroupHPKey rhs = (IGiKbSecGroupHPKey)obj;
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecGroupId() != rhs.getRequiredSecGroupId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbSecGroupByClusterIdxKey rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbSecGroupByClusterVisIdxKey rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredIsVisible() != rhs.getRequiredIsVisible() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbSecGroupByUNameIdxKey rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredName() != null ) {
				if( rhs.getRequiredName() != null ) {
					if( ! getRequiredName().equals( rhs.getRequiredName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredName() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtSecGroup rhs ) {
			if( ! getCreatedByUserId().equals( rhs.getCreatedByUserId() ) ) {
				return( false );
			}
			if( ! getCreatedAt().equals( rhs.getCreatedAt() ) ) {
				return( false );
			}
			if( ! getUpdatedByUserId().equals( rhs.getUpdatedByUserId() ) ) {
				return( false );
			}
			if( ! getUpdatedAt().equals( rhs.getUpdatedAt() ) ) {
				return( false );
			}
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecGroupId() != rhs.getRequiredSecGroupId() ) {
				return( false );
			}
			if( getRequiredName() != null ) {
				if( rhs.getRequiredName() != null ) {
					if( ! getRequiredName().equals( rhs.getRequiredName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredName() != null ) {
					return( false );
				}
			}
			if( getRequiredIsVisible() != rhs.getRequiredIsVisible() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtSecGroupH rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecGroupId() != rhs.getRequiredSecGroupId() ) {
				return( false );
			}
			if( getRequiredName() != null ) {
				if( rhs.getRequiredName() != null ) {
					if( ! getRequiredName().equals( rhs.getRequiredName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredName() != null ) {
					return( false );
				}
			}
			if( getRequiredIsVisible() != rhs.getRequiredIsVisible() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtSecGroupHPKey rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecGroupId() != rhs.getRequiredSecGroupId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbSecGroupByClusterIdxKey rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbSecGroupByClusterVisIdxKey rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredIsVisible() != rhs.getRequiredIsVisible() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbSecGroupByUNameIdxKey rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredName() != null ) {
				if( rhs.getRequiredName() != null ) {
					if( ! getRequiredName().equals( rhs.getRequiredName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredName() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubSecGroup rhs ) {
			if( ! getCreatedByUserId().equals( rhs.getCreatedByUserId() ) ) {
				return( false );
			}
			if( ! getCreatedAt().equals( rhs.getCreatedAt() ) ) {
				return( false );
			}
			if( ! getUpdatedByUserId().equals( rhs.getUpdatedByUserId() ) ) {
				return( false );
			}
			if( ! getUpdatedAt().equals( rhs.getUpdatedAt() ) ) {
				return( false );
			}
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecGroupId() != rhs.getRequiredSecGroupId() ) {
				return( false );
			}
			if( getRequiredName() != null ) {
				if( rhs.getRequiredName() != null ) {
					if( ! getRequiredName().equals( rhs.getRequiredName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredName() != null ) {
					return( false );
				}
			}
			if( getRequiredIsVisible() != rhs.getRequiredIsVisible() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubSecGroupH rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecGroupId() != rhs.getRequiredSecGroupId() ) {
				return( false );
			}
			if( getRequiredName() != null ) {
				if( rhs.getRequiredName() != null ) {
					if( ! getRequiredName().equals( rhs.getRequiredName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredName() != null ) {
					return( false );
				}
			}
			if( getRequiredIsVisible() != rhs.getRequiredIsVisible() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubSecGroupHPKey rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecGroupId() != rhs.getRequiredSecGroupId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbSecGroupByClusterIdxKey rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbSecGroupByClusterVisIdxKey rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredIsVisible() != rhs.getRequiredIsVisible() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbSecGroupByUNameIdxKey rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredName() != null ) {
				if( rhs.getRequiredName() != null ) {
					if( ! getRequiredName().equals( rhs.getRequiredName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredName() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else {
			return( false );
		}
	}

	@Override
	public int hashCode() {
		int hashCode = 0;
		hashCode = hashCode + getCreatedByUserId().hashCode();
		hashCode = hashCode + getCreatedAt().hashCode();
		hashCode = hashCode + getUpdatedByUserId().hashCode();
		hashCode = hashCode + getUpdatedAt().hashCode();
		hashCode = hashCode + (int)( getRequiredClusterId() );
		hashCode = hashCode + getRequiredSecGroupId();
		if( getRequiredName() != null ) {
			hashCode = hashCode + getRequiredName().hashCode();
		}
		if( getRequiredIsVisible() ) {
			hashCode = ( hashCode * 2 ) + 1;
		}
		else {
			hashCode = hashCode * 2;
		}
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if( obj == null ) {
			return( -1 );
		}
		else if( obj instanceof IGiKbSecGroup rhs ) {
			cmp = 0;
			{
				cmp = getCreatedByUserId().compareTo( rhs.getCreatedByUserId() );
				if( cmp != 0 ) {
					return( cmp );
				}

				cmp = getCreatedAt().compareTo( rhs.getCreatedAt() );
				if( cmp != 0 ) {
					return( cmp );
				}

				cmp = getUpdatedByUserId().compareTo( rhs.getUpdatedByUserId() );
				if( cmp != 0 ) {
					return( cmp );
				}

				cmp = getUpdatedAt().compareTo( rhs.getUpdatedAt() );
				if( cmp != 0 ) {
					return( cmp );
				}
			}
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecGroupId() < rhs.getRequiredSecGroupId() ) {
				return( -1 );
			}
			else if( getRequiredSecGroupId() > rhs.getRequiredSecGroupId() ) {
				return( 1 );
			}
			if (getRequiredName() != null) {
				if (rhs.getRequiredName() != null) {
					cmp = getRequiredName().compareTo( rhs.getRequiredName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredName() != null) {
				return( -1 );
			}
			if( getRequiredIsVisible() ) {
				if( ! rhs.getRequiredIsVisible() ) {
					return( 1 );
				}
			}
			else {
				if( rhs.getRequiredIsVisible() ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbSecGroupHPKey rhs ) {
			if( getRequiredRevision() < rhs.getRequiredRevision() ) {
				return( -1 );
			}
			else if( getRequiredRevision() > rhs.getRequiredRevision() ) {
				return( 1 );
			}
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecGroupId() < rhs.getRequiredSecGroupId() ) {
				return( -1 );
			}
			else if( getRequiredSecGroupId() > rhs.getRequiredSecGroupId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbSecGroupH rhs ) {
			cmp = 0;
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecGroupId() < rhs.getRequiredSecGroupId() ) {
				return( -1 );
			}
			else if( getRequiredSecGroupId() > rhs.getRequiredSecGroupId() ) {
				return( 1 );
			}
			if (getRequiredName() != null) {
				if (rhs.getRequiredName() != null) {
					cmp = getRequiredName().compareTo( rhs.getRequiredName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredName() != null) {
				return( -1 );
			}
			if( getRequiredIsVisible() ) {
				if( ! rhs.getRequiredIsVisible() ) {
					return( 1 );
				}
			}
			else {
				if( rhs.getRequiredIsVisible() ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbSecGroupByClusterIdxKey rhs ) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbSecGroupByClusterVisIdxKey rhs ) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredIsVisible() ) {
				if( ! rhs.getRequiredIsVisible() ) {
					return( 1 );
				}
			}
			else {
				if( rhs.getRequiredIsVisible() ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbSecGroupByUNameIdxKey rhs ) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if (getRequiredName() != null) {
				if (rhs.getRequiredName() != null) {
					cmp = getRequiredName().compareTo( rhs.getRequiredName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredName() != null) {
				return( -1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtSecGroup rhs ) {
			cmp = 0;
			{
				cmp = getCreatedByUserId().compareTo( rhs.getCreatedByUserId() );
				if( cmp != 0 ) {
					return( cmp );
				}

				cmp = getCreatedAt().compareTo( rhs.getCreatedAt() );
				if( cmp != 0 ) {
					return( cmp );
				}

				cmp = getUpdatedByUserId().compareTo( rhs.getUpdatedByUserId() );
				if( cmp != 0 ) {
					return( cmp );
				}

				cmp = getUpdatedAt().compareTo( rhs.getUpdatedAt() );
				if( cmp != 0 ) {
					return( cmp );
				}
			}
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecGroupId() < rhs.getRequiredSecGroupId() ) {
				return( -1 );
			}
			else if( getRequiredSecGroupId() > rhs.getRequiredSecGroupId() ) {
				return( 1 );
			}
			if (getRequiredName() != null) {
				if (rhs.getRequiredName() != null) {
					cmp = getRequiredName().compareTo( rhs.getRequiredName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredName() != null) {
				return( -1 );
			}
			if( getRequiredIsVisible() ) {
				if( ! rhs.getRequiredIsVisible() ) {
					return( 1 );
				}
			}
			else {
				if( rhs.getRequiredIsVisible() ) {
					return( -1 );
				}
			}
			return( 0 );
 		}
		else if( obj instanceof IGiKbProtSecGroupHPKey rhs ) {
			if( getRequiredRevision() < rhs.getRequiredRevision() ) {
				return( -1 );
			}
			else if( getRequiredRevision() > rhs.getRequiredRevision() ) {
				return( 1 );
			}
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecGroupId() < rhs.getRequiredSecGroupId() ) {
				return( -1 );
			}
			else if( getRequiredSecGroupId() > rhs.getRequiredSecGroupId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbProtSecGroupH rhs ) {
			cmp = 0;
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecGroupId() < rhs.getRequiredSecGroupId() ) {
				return( -1 );
			}
			else if( getRequiredSecGroupId() > rhs.getRequiredSecGroupId() ) {
				return( 1 );
			}
			if (getRequiredName() != null) {
				if (rhs.getRequiredName() != null) {
					cmp = getRequiredName().compareTo( rhs.getRequiredName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredName() != null) {
				return( -1 );
			}
			if( getRequiredIsVisible() ) {
				if( ! rhs.getRequiredIsVisible() ) {
					return( 1 );
				}
			}
			else {
				if( rhs.getRequiredIsVisible() ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbProtSecGroupByClusterIdxKey rhs ) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtSecGroupByClusterVisIdxKey rhs ) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredIsVisible() ) {
				if( ! rhs.getRequiredIsVisible() ) {
					return( 1 );
				}
			}
			else {
				if( rhs.getRequiredIsVisible() ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtSecGroupByUNameIdxKey rhs ) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if (getRequiredName() != null) {
				if (rhs.getRequiredName() != null) {
					cmp = getRequiredName().compareTo( rhs.getRequiredName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredName() != null) {
				return( -1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubSecGroup rhs ) {
			cmp = 0;
			{
				cmp = getCreatedByUserId().compareTo( rhs.getCreatedByUserId() );
				if( cmp != 0 ) {
					return( cmp );
				}

				cmp = getCreatedAt().compareTo( rhs.getCreatedAt() );
				if( cmp != 0 ) {
					return( cmp );
				}

				cmp = getUpdatedByUserId().compareTo( rhs.getUpdatedByUserId() );
				if( cmp != 0 ) {
					return( cmp );
				}

				cmp = getUpdatedAt().compareTo( rhs.getUpdatedAt() );
				if( cmp != 0 ) {
					return( cmp );
				}
			}
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecGroupId() < rhs.getRequiredSecGroupId() ) {
				return( -1 );
			}
			else if( getRequiredSecGroupId() > rhs.getRequiredSecGroupId() ) {
				return( 1 );
			}
			if (getRequiredName() != null) {
				if (rhs.getRequiredName() != null) {
					cmp = getRequiredName().compareTo( rhs.getRequiredName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredName() != null) {
				return( -1 );
			}
			if( getRequiredIsVisible() ) {
				if( ! rhs.getRequiredIsVisible() ) {
					return( 1 );
				}
			}
			else {
				if( rhs.getRequiredIsVisible() ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbPubSecGroupHPKey rhs ) {
			if( getRequiredRevision() < rhs.getRequiredRevision() ) {
				return( -1 );
			}
			else if( getRequiredRevision() > rhs.getRequiredRevision() ) {
				return( 1 );
			}
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecGroupId() < rhs.getRequiredSecGroupId() ) {
				return( -1 );
			}
			else if( getRequiredSecGroupId() > rhs.getRequiredSecGroupId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbPubSecGroupH rhs ) {
			cmp = 0;
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecGroupId() < rhs.getRequiredSecGroupId() ) {
				return( -1 );
			}
			else if( getRequiredSecGroupId() > rhs.getRequiredSecGroupId() ) {
				return( 1 );
			}
			if (getRequiredName() != null) {
				if (rhs.getRequiredName() != null) {
					cmp = getRequiredName().compareTo( rhs.getRequiredName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredName() != null) {
				return( -1 );
			}
			if( getRequiredIsVisible() ) {
				if( ! rhs.getRequiredIsVisible() ) {
					return( 1 );
				}
			}
			else {
				if( rhs.getRequiredIsVisible() ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbPubSecGroupByClusterIdxKey rhs ) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubSecGroupByClusterVisIdxKey rhs ) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredIsVisible() ) {
				if( ! rhs.getRequiredIsVisible() ) {
					return( 1 );
				}
			}
			else {
				if( rhs.getRequiredIsVisible() ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubSecGroupByUNameIdxKey rhs ) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if (getRequiredName() != null) {
				if (rhs.getRequiredName() != null) {
					cmp = getRequiredName().compareTo( rhs.getRequiredName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredName() != null) {
				return( -1 );
			}			return( 0 );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"obj",
				obj,
				null );
		}
	}

	@Override
	public void set( IGiKbSecGroup src ) {
		setSecGroup( src );
	}

	@Override
	public void setSecGroup( IGiKbSecGroup src ) {
		setRequiredContainerCluster(src.getRequiredContainerCluster());
		setRequiredClusterId(src.getRequiredClusterId());
		setRequiredSecGroupId(src.getRequiredSecGroupId());
		setRequiredRevision( src.getRequiredRevision() );
		setCreatedByUserId( src.getCreatedByUserId() );
		setCreatedAt( src.getCreatedAt() );
		setUpdatedByUserId( src.getUpdatedByUserId() );
		setUpdatedAt( src.getUpdatedAt() );
		setRequiredName(src.getRequiredName());
		setRequiredIsVisible(src.getRequiredIsVisible());
	}

	@Override
	public void set( IGiKbSecGroupH src ) {
		setSecGroup( src );
	}

	@Override
	public void setSecGroup( IGiKbSecGroupH src ) {
		setRequiredContainerCluster(src.getRequiredContainerCluster());
		setRequiredClusterId(src.getRequiredClusterId());
		setRequiredSecGroupId(src.getRequiredSecGroupId());
		setRequiredName(src.getRequiredName());
		setRequiredIsVisible(src.getRequiredIsVisible());
	}

	@Override
	public void set( IGiKbProtSecGroup src ) {
		setSecGroup( src );
	}

	@Override
	public void setSecGroup( IGiKbProtSecGroup src ) {
		setRequiredContainerCluster(src.getRequiredContainerCluster());
		setRequiredClusterId(src.getRequiredClusterId());
		setRequiredSecGroupId(src.getRequiredSecGroupId());
		setRequiredRevision( src.getRequiredRevision() );
		setCreatedByUserId( src.getCreatedByUserId() );
		setCreatedAt( src.getCreatedAt() );
		setUpdatedByUserId( src.getUpdatedByUserId() );
		setUpdatedAt( src.getUpdatedAt() );
		setRequiredName(src.getRequiredName());
		setRequiredIsVisible(src.getRequiredIsVisible());
	}

	@Override
	public void set( IGiKbProtSecGroupH src ) {
		setSecGroup( src );
	}

	@Override
	public void setSecGroup( IGiKbProtSecGroupH src ) {
		setRequiredContainerCluster(src.getRequiredContainerCluster());
		setRequiredClusterId(src.getRequiredClusterId());
		setRequiredSecGroupId(src.getRequiredSecGroupId());
		setRequiredName(src.getRequiredName());
		setRequiredIsVisible(src.getRequiredIsVisible());
	}

	@Override
	public void set( IGiKbPubSecGroup src ) {
		setSecGroup( src );
	}

	@Override
	public void setSecGroup( IGiKbPubSecGroup src ) {
		setRequiredContainerCluster(src.getRequiredContainerCluster());
		setRequiredClusterId(src.getRequiredClusterId());
		setRequiredSecGroupId(src.getRequiredSecGroupId());
		setRequiredRevision( src.getRequiredRevision() );
		setCreatedByUserId( src.getCreatedByUserId() );
		setCreatedAt( src.getCreatedAt() );
		setUpdatedByUserId( src.getUpdatedByUserId() );
		setUpdatedAt( src.getUpdatedAt() );
		setRequiredName(src.getRequiredName());
		setRequiredIsVisible(src.getRequiredIsVisible());
	}

	@Override
	public void set( IGiKbPubSecGroupH src ) {
		setSecGroup( src );
	}

	@Override
	public void setSecGroup( IGiKbPubSecGroupH src ) {
		setRequiredContainerCluster(src.getRequiredContainerCluster());
		setRequiredClusterId(src.getRequiredClusterId());
		setRequiredSecGroupId(src.getRequiredSecGroupId());
		setRequiredName(src.getRequiredName());
		setRequiredIsVisible(src.getRequiredIsVisible());
	}

	@Override
	public String getXmlAttrFragment() {
		String ret = pkey.getXmlAttrFragment() 
			+ " classCode=\"" + getClassCode() + "\""
			+ " RequiredRevision=\"" + Integer.toString( getRequiredRevision() ) + "\""
			+ " RequiredClusterId=" + "\"" + Long.toString( getRequiredClusterId() ) + "\""
			+ " RequiredSecGroupId=" + "\"" + Integer.toString( getRequiredSecGroupId() ) + "\""
			+ " RequiredName=" + "\"" + StringEscapeUtils.escapeXml11( getRequiredName() ) + "\""
			+ " RequiredIsVisible=" + (( getRequiredIsVisible() ) ? "\"true\"" : "\"false\"" );
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbBuffSecGroup" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
