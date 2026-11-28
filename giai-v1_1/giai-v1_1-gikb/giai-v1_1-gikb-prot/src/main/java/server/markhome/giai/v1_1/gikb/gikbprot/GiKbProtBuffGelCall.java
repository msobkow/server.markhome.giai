// Description: Java 17 implJustProtementation of a GelCall buffer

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

public class GiKbProtBuffGelCall
	extends GiKbProtBuffGelInstruction
	implements IGiKbGelCall
{
	protected Long optionalSeqInstTenantId;
	protected Long optionalSeqInstGelCacheId;
	protected Long optionalSeqInstId;
	protected Long optionalCallInstTenantId;
	protected Long optionalCallInstGelCacheId;
	protected Long optionalCallInstId;
	protected Long optionalPrevInstTenantId;
	protected Long optionalPrevInstGelCacheId;
	protected Long optionalPrevInstGelInstId;
	protected Long optionalNextInstTenantId;
	protected Long optionalNextInstGelCacheId;
	protected Long optionalNextInstGelInstId;

	public GiKbProtBuffGelCall() {
		super();
		optionalSeqInstTenantId = null;
		optionalSeqInstGelCacheId = null;
		optionalSeqInstId = null;
		optionalCallInstTenantId = null;
		optionalCallInstGelCacheId = null;
		optionalCallInstId = null;
		optionalPrevInstTenantId = null;
		optionalPrevInstGelCacheId = null;
		optionalPrevInstGelInstId = null;
		optionalNextInstTenantId = null;
		optionalNextInstGelCacheId = null;
		optionalNextInstGelInstId = null;
	}

	@Override
	public int getClassCode() {
		return( IGiKbProtGelCall.CLASS_CODE );
	}

	@Override
	public IGiKbProtGelSequence getOptionalParentSeqInst(Long argSeqInstTenantId,
		Long argSeqInstGelCacheId,
		Long argSeqInstId) {
		IGiKbProtSchema targetBackingGiKb = IGiKbProtSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalParentSeqInst", 0, "IGiKbProtSchema.getBackingGiKb()");
		}
		IGiKbProtGelSequenceTable targetTable = targetBackingGiKb.getTableGelSequence();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalParentSeqInst", 0, "IGiKbProtSchema.getBackingGiKb().getTableGelSequence()");
		}
		return(targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalSeqInstTenantId(), getOptionalSeqInstGelCacheId(), getOptionalSeqInstId()));
	}

	@Override
	public void setOptionalParentSeqInst(Long argSeqInstTenantId,
		Long argSeqInstGelCacheId,
		Long argSeqInstId) {
		IGiKbProtSchema targetBackingGiKb = IGiKbProtSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalParentSeqInst-args", 0, "IGiKbProtSchema.getBackingGiKb()");
		}
		IGiKbProtGelSequenceTable targetTable = targetBackingGiKb.getTableGelSequence();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalParentSeqInst", 0, "IGiKbSchema.getBackingGiKb().getTableGelSequence()");
		}
		IGiKbProtGelSequence found = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argSeqInstTenantId, argSeqInstGelCacheId, argSeqInstId);
		if (found == null || (found != null && ((found instanceof IGiKbProtGelSequence) || (found instanceof IGiKbProtGelSequence) || (found instanceof IGiKbPubGelSequence)))) {
			super.setOptionalParentSeqInst(argSeqInstTenantId, argSeqInstGelCacheId, argSeqInstId);
		optionalSeqInstTenantId = argSeqInstTenantId;
		optionalSeqInstGelCacheId = argSeqInstGelCacheId;
		optionalSeqInstId = argSeqInstId;
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setOptionalParentSeqInst-args", "found", found, "IGiKbProtGelSequenceIGiKbProtGelSequenceIGiKbPubGelSequence");
		}
	}

	@Override
	public void setOptionalParentSeqInst(IGiKbProtGelSequence argObj) {

		if(argObj == null) {
			setJustProtOptionalSeqInstTenantId(null);
			setJustProtOptionalSeqInstGelCacheId(null);
			setJustProtOptionalSeqInstId(null);
		}
		else {
			setJustProtOptionalSeqInstTenantId(argObj.getRequiredTenantId());
			setJustProtOptionalSeqInstGelCacheId(argObj.getRequiredGelCacheId());
			setJustProtOptionalSeqInstId(argObj.getRequiredGelInstId());
		}
	}

	@Override
	public void setOptionalParentSeqInst(IGiKbPubGelSequence argObj) {

		if(argObj == null) {
			setJustProtOptionalSeqInstTenantId(null);
			setJustProtOptionalSeqInstGelCacheId(null);
			setJustProtOptionalSeqInstId(null);
		}
		else {
			setJustProtOptionalSeqInstTenantId(argObj.getRequiredTenantId());
			setJustProtOptionalSeqInstGelCacheId(argObj.getRequiredGelCacheId());
			setJustProtOptionalSeqInstId(argObj.getRequiredGelInstId());
		}
	}

	@Override
	public IGiKbProtGelInstruction getOptionalLookupCallInst(Long argCallInstTenantId,
		Long argCallInstGelCacheId,
		Long argCallInstId) {
		IGiKbProtSchema targetBackingGiKb = IGiKbProtSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupCallInst", 0, "IGiKbProtSchema.getBackingGiKb()");
		}
		IGiKbProtGelInstructionTable targetTable = targetBackingGiKb.getTableGelInstruction();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupCallInst", 0, "IGiKbProtSchema.getBackingGiKb().getTableGelInstruction()");
		}
		return(targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalCallInstTenantId(), getOptionalCallInstGelCacheId(), getOptionalCallInstId()));
	}

	@Override
	public void setOptionalLookupCallInst(Long argCallInstTenantId,
		Long argCallInstGelCacheId,
		Long argCallInstId) {
		IGiKbProtSchema targetBackingGiKb = IGiKbProtSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupCallInst-args", 0, "IGiKbProtSchema.getBackingGiKb()");
		}
		IGiKbProtGelInstructionTable targetTable = targetBackingGiKb.getTableGelInstruction();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupCallInst", 0, "IGiKbSchema.getBackingGiKb().getTableGelInstruction()");
		}
		IGiKbProtGelInstruction found = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argCallInstTenantId, argCallInstGelCacheId, argCallInstId);
		if (found == null || (found != null && ((found instanceof IGiKbProtGelInstruction) || (found instanceof IGiKbProtGelInstruction) || (found instanceof IGiKbPubGelInstruction)))) {
			super.setOptionalLookupCallInst(argCallInstTenantId, argCallInstGelCacheId, argCallInstId);
		optionalCallInstTenantId = argCallInstTenantId;
		optionalCallInstGelCacheId = argCallInstGelCacheId;
		optionalCallInstId = argCallInstId;
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setOptionalLookupCallInst-args", "found", found, "IGiKbProtGelInstructionIGiKbProtGelInstructionIGiKbPubGelInstruction");
		}
	}

	@Override
	public void setOptionalLookupCallInst(IGiKbProtGelInstruction argObj) {

		if(argObj == null) {
			setJustProtOptionalCallInstTenantId(null);
			setJustProtOptionalCallInstGelCacheId(null);
			setJustProtOptionalCallInstId(null);
		}
		else {
			setJustProtOptionalCallInstTenantId(argObj.getRequiredTenantId());
			setJustProtOptionalCallInstGelCacheId(argObj.getRequiredGelCacheId());
			setJustProtOptionalCallInstId(argObj.getRequiredGelInstId());
		}
	}

	@Override
	public void setOptionalLookupCallInst(IGiKbPubGelInstruction argObj) {

		if(argObj == null) {
			setJustProtOptionalCallInstTenantId(null);
			setJustProtOptionalCallInstGelCacheId(null);
			setJustProtOptionalCallInstId(null);
		}
		else {
			setJustProtOptionalCallInstTenantId(argObj.getRequiredTenantId());
			setJustProtOptionalCallInstGelCacheId(argObj.getRequiredGelCacheId());
			setJustProtOptionalCallInstId(argObj.getRequiredGelInstId());
		}
	}

	@Override
	public IGiKbProtGelCall getOptionalLookupPrevInst(Long argPrevInstTenantId,
		Long argPrevInstGelCacheId,
		Long argPrevInstGelInstId) {
		IGiKbProtSchema targetBackingGiKb = IGiKbProtSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupPrevInst", 0, "IGiKbProtSchema.getBackingGiKb()");
		}
		IGiKbProtGelCallTable targetTable = targetBackingGiKb.getTableGelCall();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupPrevInst", 0, "IGiKbProtSchema.getBackingGiKb().getTableGelCall()");
		}
		return(targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalPrevInstTenantId(), getOptionalPrevInstGelCacheId(), getOptionalPrevInstGelInstId()));
	}

	@Override
	public void setOptionalLookupPrevInst(Long argPrevInstTenantId,
		Long argPrevInstGelCacheId,
		Long argPrevInstGelInstId) {
		IGiKbProtSchema targetBackingGiKb = IGiKbProtSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupPrevInst-args", 0, "IGiKbProtSchema.getBackingGiKb()");
		}
		IGiKbProtGelCallTable targetTable = targetBackingGiKb.getTableGelCall();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupPrevInst", 0, "IGiKbSchema.getBackingGiKb().getTableGelCall()");
		}
		IGiKbProtGelCall found = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argPrevInstTenantId, argPrevInstGelCacheId, argPrevInstGelInstId);
		if (found == null || (found != null && ((found instanceof IGiKbProtGelCall) || (found instanceof IGiKbProtGelCall) || (found instanceof IGiKbPubGelCall)))) {
			super.setOptionalLookupPrevInst(argPrevInstTenantId, argPrevInstGelCacheId, argPrevInstGelInstId);
		optionalPrevInstTenantId = argPrevInstTenantId;
		optionalPrevInstGelCacheId = argPrevInstGelCacheId;
		optionalPrevInstGelInstId = argPrevInstGelInstId;
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setOptionalLookupPrevInst-args", "found", found, "IGiKbProtGelCallIGiKbProtGelCallIGiKbPubGelCall");
		}
	}

	@Override
	public void setOptionalLookupPrevInst(IGiKbProtGelCall argObj) {

		if(argObj == null) {
			setJustProtOptionalPrevInstTenantId(null);
			setJustProtOptionalPrevInstGelCacheId(null);
			setJustProtOptionalPrevInstGelInstId(null);
		}
		else {
			setJustProtOptionalPrevInstTenantId(argObj.getRequiredTenantId());
			setJustProtOptionalPrevInstGelCacheId(argObj.getRequiredGelCacheId());
			setJustProtOptionalPrevInstGelInstId(argObj.getRequiredGelInstId());
		}
	}

	@Override
	public void setOptionalLookupPrevInst(IGiKbPubGelCall argObj) {

		if(argObj == null) {
			setJustProtOptionalPrevInstTenantId(null);
			setJustProtOptionalPrevInstGelCacheId(null);
			setJustProtOptionalPrevInstGelInstId(null);
		}
		else {
			setJustProtOptionalPrevInstTenantId(argObj.getRequiredTenantId());
			setJustProtOptionalPrevInstGelCacheId(argObj.getRequiredGelCacheId());
			setJustProtOptionalPrevInstGelInstId(argObj.getRequiredGelInstId());
		}
	}

	@Override
	public IGiKbProtGelCall getOptionalLookupNextInst(Long argNextInstTenantId,
		Long argNextInstGelCacheId,
		Long argNextInstGelInstId) {
		IGiKbProtSchema targetBackingGiKb = IGiKbProtSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupNextInst", 0, "IGiKbProtSchema.getBackingGiKb()");
		}
		IGiKbProtGelCallTable targetTable = targetBackingGiKb.getTableGelCall();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupNextInst", 0, "IGiKbProtSchema.getBackingGiKb().getTableGelCall()");
		}
		return(targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalNextInstTenantId(), getOptionalNextInstGelCacheId(), getOptionalNextInstGelInstId()));
	}

	@Override
	public void setOptionalLookupNextInst(Long argNextInstTenantId,
		Long argNextInstGelCacheId,
		Long argNextInstGelInstId) {
		IGiKbProtSchema targetBackingGiKb = IGiKbProtSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupNextInst-args", 0, "IGiKbProtSchema.getBackingGiKb()");
		}
		IGiKbProtGelCallTable targetTable = targetBackingGiKb.getTableGelCall();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupNextInst", 0, "IGiKbSchema.getBackingGiKb().getTableGelCall()");
		}
		IGiKbProtGelCall found = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argNextInstTenantId, argNextInstGelCacheId, argNextInstGelInstId);
		if (found == null || (found != null && ((found instanceof IGiKbProtGelCall) || (found instanceof IGiKbProtGelCall) || (found instanceof IGiKbPubGelCall)))) {
			super.setOptionalLookupNextInst(argNextInstTenantId, argNextInstGelCacheId, argNextInstGelInstId);
		optionalNextInstTenantId = argNextInstTenantId;
		optionalNextInstGelCacheId = argNextInstGelCacheId;
		optionalNextInstGelInstId = argNextInstGelInstId;
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setOptionalLookupNextInst-args", "found", found, "IGiKbProtGelCallIGiKbProtGelCallIGiKbPubGelCall");
		}
	}

	@Override
	public void setOptionalLookupNextInst(IGiKbProtGelCall argObj) {

		if(argObj == null) {
			setJustProtOptionalNextInstTenantId(null);
			setJustProtOptionalNextInstGelCacheId(null);
			setJustProtOptionalNextInstGelInstId(null);
		}
		else {
			setJustProtOptionalNextInstTenantId(argObj.getRequiredTenantId());
			setJustProtOptionalNextInstGelCacheId(argObj.getRequiredGelCacheId());
			setJustProtOptionalNextInstGelInstId(argObj.getRequiredGelInstId());
		}
	}

	@Override
	public void setOptionalLookupNextInst(IGiKbPubGelCall argObj) {

		if(argObj == null) {
			setJustProtOptionalNextInstTenantId(null);
			setJustProtOptionalNextInstGelCacheId(null);
			setJustProtOptionalNextInstGelInstId(null);
		}
		else {
			setJustProtOptionalNextInstTenantId(argObj.getRequiredTenantId());
			setJustProtOptionalNextInstGelCacheId(argObj.getRequiredGelCacheId());
			setJustProtOptionalNextInstGelInstId(argObj.getRequiredGelInstId());
		}
	}

	@Override
	public Long getOptionalSeqInstTenantId() {
		return(optionalSeqInstTenantId);
	}

	@Override
	public void setOptionalSeqInstTenantId( Long value ) {
		if( value < IGiKbPubGelCall.SEQINSTTENANTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalSeqInstTenantId",
				1,
				"value",
				value,
				IGiKbPubGelCall.SEQINSTTENANTID_MIN_VALUE );
		}
		optionalSeqInstTenantId = value;
	}

	@Override
	public Long getOptionalSeqInstGelCacheId() {
		return(optionalSeqInstGelCacheId);
	}

	@Override
	public void setOptionalSeqInstGelCacheId( Long value ) {
		if( value < IGiKbPubGelCall.SEQINSTGELCACHEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalSeqInstGelCacheId",
				1,
				"value",
				value,
				IGiKbPubGelCall.SEQINSTGELCACHEID_MIN_VALUE );
		}
		optionalSeqInstGelCacheId = value;
	}

	@Override
	public Long getOptionalSeqInstId() {
		return(optionalSeqInstId);
	}

	@Override
	public void setOptionalSeqInstId( Long value ) {
		if( value < IGiKbPubGelCall.SEQINSTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalSeqInstId",
				1,
				"value",
				value,
				IGiKbPubGelCall.SEQINSTID_MIN_VALUE );
		}
		optionalSeqInstId = value;
	}

	@Override
	public Long getOptionalCallInstTenantId() {
		return(optionalCallInstTenantId);
	}

	@Override
	public void setOptionalCallInstTenantId( Long value ) {
		if( value < IGiKbPubGelCall.CALLINSTTENANTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalCallInstTenantId",
				1,
				"value",
				value,
				IGiKbPubGelCall.CALLINSTTENANTID_MIN_VALUE );
		}
		optionalCallInstTenantId = value;
	}

	@Override
	public Long getOptionalCallInstGelCacheId() {
		return(optionalCallInstGelCacheId);
	}

	@Override
	public void setOptionalCallInstGelCacheId( Long value ) {
		if( value < IGiKbPubGelCall.CALLINSTGELCACHEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalCallInstGelCacheId",
				1,
				"value",
				value,
				IGiKbPubGelCall.CALLINSTGELCACHEID_MIN_VALUE );
		}
		optionalCallInstGelCacheId = value;
	}

	@Override
	public Long getOptionalCallInstId() {
		return(optionalCallInstId);
	}

	@Override
	public void setOptionalCallInstId( Long value ) {
		if( value < IGiKbPubGelCall.CALLINSTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalCallInstId",
				1,
				"value",
				value,
				IGiKbPubGelCall.CALLINSTID_MIN_VALUE );
		}
		optionalCallInstId = value;
	}

	@Override
	public Long getOptionalPrevInstTenantId() {
		return(optionalPrevInstTenantId);
	}

	@Override
	public void setOptionalPrevInstTenantId( Long value ) {
		if( value < IGiKbPubGelCall.PREVINSTTENANTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalPrevInstTenantId",
				1,
				"value",
				value,
				IGiKbPubGelCall.PREVINSTTENANTID_MIN_VALUE );
		}
		optionalPrevInstTenantId = value;
	}

	@Override
	public Long getOptionalPrevInstGelCacheId() {
		return(optionalPrevInstGelCacheId);
	}

	@Override
	public void setOptionalPrevInstGelCacheId( Long value ) {
		if( value < IGiKbPubGelCall.PREVINSTGELCACHEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalPrevInstGelCacheId",
				1,
				"value",
				value,
				IGiKbPubGelCall.PREVINSTGELCACHEID_MIN_VALUE );
		}
		optionalPrevInstGelCacheId = value;
	}

	@Override
	public Long getOptionalPrevInstGelInstId() {
		return(optionalPrevInstGelInstId);
	}

	@Override
	public void setOptionalPrevInstGelInstId( Long value ) {
		if( value < IGiKbPubGelCall.PREVINSTGELINSTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalPrevInstGelInstId",
				1,
				"value",
				value,
				IGiKbPubGelCall.PREVINSTGELINSTID_MIN_VALUE );
		}
		optionalPrevInstGelInstId = value;
	}

	@Override
	public Long getOptionalNextInstTenantId() {
		return(optionalNextInstTenantId);
	}

	@Override
	public void setOptionalNextInstTenantId( Long value ) {
		if( value < IGiKbPubGelCall.NEXTINSTTENANTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalNextInstTenantId",
				1,
				"value",
				value,
				IGiKbPubGelCall.NEXTINSTTENANTID_MIN_VALUE );
		}
		optionalNextInstTenantId = value;
	}

	@Override
	public Long getOptionalNextInstGelCacheId() {
		return(optionalNextInstGelCacheId);
	}

	@Override
	public void setOptionalNextInstGelCacheId( Long value ) {
		if( value < IGiKbPubGelCall.NEXTINSTGELCACHEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalNextInstGelCacheId",
				1,
				"value",
				value,
				IGiKbPubGelCall.NEXTINSTGELCACHEID_MIN_VALUE );
		}
		optionalNextInstGelCacheId = value;
	}

	@Override
	public Long getOptionalNextInstGelInstId() {
		return(optionalNextInstGelInstId);
	}

	@Override
	public void setOptionalNextInstGelInstId( Long value ) {
		if( value < IGiKbPubGelCall.NEXTINSTGELINSTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalNextInstGelInstId",
				1,
				"value",
				value,
				IGiKbPubGelCall.NEXTINSTGELINSTID_MIN_VALUE );
		}
		optionalNextInstGelInstId = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if( obj == null ) {
			return( false );
		}
		else if( obj instanceof IGiKbProtGelCall rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			if( getOptionalSeqInstTenantId() != null ) {
				if( rhs.getOptionalSeqInstTenantId() != null ) {
					if( ! getOptionalSeqInstTenantId().equals( rhs.getOptionalSeqInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSeqInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalSeqInstGelCacheId() != null ) {
				if( rhs.getOptionalSeqInstGelCacheId() != null ) {
					if( ! getOptionalSeqInstGelCacheId().equals( rhs.getOptionalSeqInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSeqInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalSeqInstId() != null ) {
				if( rhs.getOptionalSeqInstId() != null ) {
					if( ! getOptionalSeqInstId().equals( rhs.getOptionalSeqInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSeqInstId() != null ) {
					return( false );
				}
			}
			if( getOptionalCallInstTenantId() != null ) {
				if( rhs.getOptionalCallInstTenantId() != null ) {
					if( ! getOptionalCallInstTenantId().equals( rhs.getOptionalCallInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalCallInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalCallInstGelCacheId() != null ) {
				if( rhs.getOptionalCallInstGelCacheId() != null ) {
					if( ! getOptionalCallInstGelCacheId().equals( rhs.getOptionalCallInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalCallInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalCallInstId() != null ) {
				if( rhs.getOptionalCallInstId() != null ) {
					if( ! getOptionalCallInstId().equals( rhs.getOptionalCallInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalCallInstId() != null ) {
					return( false );
				}
			}
			if( getOptionalPrevInstTenantId() != null ) {
				if( rhs.getOptionalPrevInstTenantId() != null ) {
					if( ! getOptionalPrevInstTenantId().equals( rhs.getOptionalPrevInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalPrevInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalPrevInstGelCacheId() != null ) {
				if( rhs.getOptionalPrevInstGelCacheId() != null ) {
					if( ! getOptionalPrevInstGelCacheId().equals( rhs.getOptionalPrevInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalPrevInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalPrevInstGelInstId() != null ) {
				if( rhs.getOptionalPrevInstGelInstId() != null ) {
					if( ! getOptionalPrevInstGelInstId().equals( rhs.getOptionalPrevInstGelInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalPrevInstGelInstId() != null ) {
					return( false );
				}
			}
			if( getOptionalNextInstTenantId() != null ) {
				if( rhs.getOptionalNextInstTenantId() != null ) {
					if( ! getOptionalNextInstTenantId().equals( rhs.getOptionalNextInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalNextInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalNextInstGelCacheId() != null ) {
				if( rhs.getOptionalNextInstGelCacheId() != null ) {
					if( ! getOptionalNextInstGelCacheId().equals( rhs.getOptionalNextInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalNextInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalNextInstGelInstId() != null ) {
				if( rhs.getOptionalNextInstGelInstId() != null ) {
					if( ! getOptionalNextInstGelInstId().equals( rhs.getOptionalNextInstGelInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalNextInstGelInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelCallH rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			if( getOptionalSeqInstTenantId() != null ) {
				if( rhs.getOptionalSeqInstTenantId() != null ) {
					if( ! getOptionalSeqInstTenantId().equals( rhs.getOptionalSeqInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSeqInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalSeqInstGelCacheId() != null ) {
				if( rhs.getOptionalSeqInstGelCacheId() != null ) {
					if( ! getOptionalSeqInstGelCacheId().equals( rhs.getOptionalSeqInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSeqInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalSeqInstId() != null ) {
				if( rhs.getOptionalSeqInstId() != null ) {
					if( ! getOptionalSeqInstId().equals( rhs.getOptionalSeqInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSeqInstId() != null ) {
					return( false );
				}
			}
			if( getOptionalCallInstTenantId() != null ) {
				if( rhs.getOptionalCallInstTenantId() != null ) {
					if( ! getOptionalCallInstTenantId().equals( rhs.getOptionalCallInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalCallInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalCallInstGelCacheId() != null ) {
				if( rhs.getOptionalCallInstGelCacheId() != null ) {
					if( ! getOptionalCallInstGelCacheId().equals( rhs.getOptionalCallInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalCallInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalCallInstId() != null ) {
				if( rhs.getOptionalCallInstId() != null ) {
					if( ! getOptionalCallInstId().equals( rhs.getOptionalCallInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalCallInstId() != null ) {
					return( false );
				}
			}
			if( getOptionalPrevInstTenantId() != null ) {
				if( rhs.getOptionalPrevInstTenantId() != null ) {
					if( ! getOptionalPrevInstTenantId().equals( rhs.getOptionalPrevInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalPrevInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalPrevInstGelCacheId() != null ) {
				if( rhs.getOptionalPrevInstGelCacheId() != null ) {
					if( ! getOptionalPrevInstGelCacheId().equals( rhs.getOptionalPrevInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalPrevInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalPrevInstGelInstId() != null ) {
				if( rhs.getOptionalPrevInstGelInstId() != null ) {
					if( ! getOptionalPrevInstGelInstId().equals( rhs.getOptionalPrevInstGelInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalPrevInstGelInstId() != null ) {
					return( false );
				}
			}
			if( getOptionalNextInstTenantId() != null ) {
				if( rhs.getOptionalNextInstTenantId() != null ) {
					if( ! getOptionalNextInstTenantId().equals( rhs.getOptionalNextInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalNextInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalNextInstGelCacheId() != null ) {
				if( rhs.getOptionalNextInstGelCacheId() != null ) {
					if( ! getOptionalNextInstGelCacheId().equals( rhs.getOptionalNextInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalNextInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalNextInstGelInstId() != null ) {
				if( rhs.getOptionalNextInstGelInstId() != null ) {
					if( ! getOptionalNextInstGelInstId().equals( rhs.getOptionalNextInstGelInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalNextInstGelInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelInstructionHPKey ) {
			IGiKbProtGelInstructionHPKey rhs = (IGiKbProtGelInstructionHPKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelCallByCacheIdxKey rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelCallBySeqIdxKey rhs ) {
			if( getOptionalSeqInstTenantId() != null ) {
				if( rhs.getOptionalSeqInstTenantId() != null ) {
					if( ! getOptionalSeqInstTenantId().equals( rhs.getOptionalSeqInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSeqInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalSeqInstGelCacheId() != null ) {
				if( rhs.getOptionalSeqInstGelCacheId() != null ) {
					if( ! getOptionalSeqInstGelCacheId().equals( rhs.getOptionalSeqInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSeqInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalSeqInstId() != null ) {
				if( rhs.getOptionalSeqInstId() != null ) {
					if( ! getOptionalSeqInstId().equals( rhs.getOptionalSeqInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSeqInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelCallByCallInstIdxKey rhs ) {
			if( getOptionalCallInstTenantId() != null ) {
				if( rhs.getOptionalCallInstTenantId() != null ) {
					if( ! getOptionalCallInstTenantId().equals( rhs.getOptionalCallInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalCallInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalCallInstGelCacheId() != null ) {
				if( rhs.getOptionalCallInstGelCacheId() != null ) {
					if( ! getOptionalCallInstGelCacheId().equals( rhs.getOptionalCallInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalCallInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalCallInstId() != null ) {
				if( rhs.getOptionalCallInstId() != null ) {
					if( ! getOptionalCallInstId().equals( rhs.getOptionalCallInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalCallInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelCallByPrevInstIdxKey rhs ) {
			if( getOptionalPrevInstTenantId() != null ) {
				if( rhs.getOptionalPrevInstTenantId() != null ) {
					if( ! getOptionalPrevInstTenantId().equals( rhs.getOptionalPrevInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalPrevInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalPrevInstGelCacheId() != null ) {
				if( rhs.getOptionalPrevInstGelCacheId() != null ) {
					if( ! getOptionalPrevInstGelCacheId().equals( rhs.getOptionalPrevInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalPrevInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalPrevInstGelInstId() != null ) {
				if( rhs.getOptionalPrevInstGelInstId() != null ) {
					if( ! getOptionalPrevInstGelInstId().equals( rhs.getOptionalPrevInstGelInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalPrevInstGelInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelCallByNextInstIdxKey rhs ) {
			if( getOptionalNextInstTenantId() != null ) {
				if( rhs.getOptionalNextInstTenantId() != null ) {
					if( ! getOptionalNextInstTenantId().equals( rhs.getOptionalNextInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalNextInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalNextInstGelCacheId() != null ) {
				if( rhs.getOptionalNextInstGelCacheId() != null ) {
					if( ! getOptionalNextInstGelCacheId().equals( rhs.getOptionalNextInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalNextInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalNextInstGelInstId() != null ) {
				if( rhs.getOptionalNextInstGelInstId() != null ) {
					if( ! getOptionalNextInstGelInstId().equals( rhs.getOptionalNextInstGelInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalNextInstGelInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubGelCall rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			if( getOptionalSeqInstTenantId() != null ) {
				if( rhs.getOptionalSeqInstTenantId() != null ) {
					if( ! getOptionalSeqInstTenantId().equals( rhs.getOptionalSeqInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSeqInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalSeqInstGelCacheId() != null ) {
				if( rhs.getOptionalSeqInstGelCacheId() != null ) {
					if( ! getOptionalSeqInstGelCacheId().equals( rhs.getOptionalSeqInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSeqInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalSeqInstId() != null ) {
				if( rhs.getOptionalSeqInstId() != null ) {
					if( ! getOptionalSeqInstId().equals( rhs.getOptionalSeqInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSeqInstId() != null ) {
					return( false );
				}
			}
			if( getOptionalCallInstTenantId() != null ) {
				if( rhs.getOptionalCallInstTenantId() != null ) {
					if( ! getOptionalCallInstTenantId().equals( rhs.getOptionalCallInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalCallInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalCallInstGelCacheId() != null ) {
				if( rhs.getOptionalCallInstGelCacheId() != null ) {
					if( ! getOptionalCallInstGelCacheId().equals( rhs.getOptionalCallInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalCallInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalCallInstId() != null ) {
				if( rhs.getOptionalCallInstId() != null ) {
					if( ! getOptionalCallInstId().equals( rhs.getOptionalCallInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalCallInstId() != null ) {
					return( false );
				}
			}
			if( getOptionalPrevInstTenantId() != null ) {
				if( rhs.getOptionalPrevInstTenantId() != null ) {
					if( ! getOptionalPrevInstTenantId().equals( rhs.getOptionalPrevInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalPrevInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalPrevInstGelCacheId() != null ) {
				if( rhs.getOptionalPrevInstGelCacheId() != null ) {
					if( ! getOptionalPrevInstGelCacheId().equals( rhs.getOptionalPrevInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalPrevInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalPrevInstGelInstId() != null ) {
				if( rhs.getOptionalPrevInstGelInstId() != null ) {
					if( ! getOptionalPrevInstGelInstId().equals( rhs.getOptionalPrevInstGelInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalPrevInstGelInstId() != null ) {
					return( false );
				}
			}
			if( getOptionalNextInstTenantId() != null ) {
				if( rhs.getOptionalNextInstTenantId() != null ) {
					if( ! getOptionalNextInstTenantId().equals( rhs.getOptionalNextInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalNextInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalNextInstGelCacheId() != null ) {
				if( rhs.getOptionalNextInstGelCacheId() != null ) {
					if( ! getOptionalNextInstGelCacheId().equals( rhs.getOptionalNextInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalNextInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalNextInstGelInstId() != null ) {
				if( rhs.getOptionalNextInstGelInstId() != null ) {
					if( ! getOptionalNextInstGelInstId().equals( rhs.getOptionalNextInstGelInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalNextInstGelInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubGelCallH rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			if( getOptionalSeqInstTenantId() != null ) {
				if( rhs.getOptionalSeqInstTenantId() != null ) {
					if( ! getOptionalSeqInstTenantId().equals( rhs.getOptionalSeqInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSeqInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalSeqInstGelCacheId() != null ) {
				if( rhs.getOptionalSeqInstGelCacheId() != null ) {
					if( ! getOptionalSeqInstGelCacheId().equals( rhs.getOptionalSeqInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSeqInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalSeqInstId() != null ) {
				if( rhs.getOptionalSeqInstId() != null ) {
					if( ! getOptionalSeqInstId().equals( rhs.getOptionalSeqInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSeqInstId() != null ) {
					return( false );
				}
			}
			if( getOptionalCallInstTenantId() != null ) {
				if( rhs.getOptionalCallInstTenantId() != null ) {
					if( ! getOptionalCallInstTenantId().equals( rhs.getOptionalCallInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalCallInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalCallInstGelCacheId() != null ) {
				if( rhs.getOptionalCallInstGelCacheId() != null ) {
					if( ! getOptionalCallInstGelCacheId().equals( rhs.getOptionalCallInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalCallInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalCallInstId() != null ) {
				if( rhs.getOptionalCallInstId() != null ) {
					if( ! getOptionalCallInstId().equals( rhs.getOptionalCallInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalCallInstId() != null ) {
					return( false );
				}
			}
			if( getOptionalPrevInstTenantId() != null ) {
				if( rhs.getOptionalPrevInstTenantId() != null ) {
					if( ! getOptionalPrevInstTenantId().equals( rhs.getOptionalPrevInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalPrevInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalPrevInstGelCacheId() != null ) {
				if( rhs.getOptionalPrevInstGelCacheId() != null ) {
					if( ! getOptionalPrevInstGelCacheId().equals( rhs.getOptionalPrevInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalPrevInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalPrevInstGelInstId() != null ) {
				if( rhs.getOptionalPrevInstGelInstId() != null ) {
					if( ! getOptionalPrevInstGelInstId().equals( rhs.getOptionalPrevInstGelInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalPrevInstGelInstId() != null ) {
					return( false );
				}
			}
			if( getOptionalNextInstTenantId() != null ) {
				if( rhs.getOptionalNextInstTenantId() != null ) {
					if( ! getOptionalNextInstTenantId().equals( rhs.getOptionalNextInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalNextInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalNextInstGelCacheId() != null ) {
				if( rhs.getOptionalNextInstGelCacheId() != null ) {
					if( ! getOptionalNextInstGelCacheId().equals( rhs.getOptionalNextInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalNextInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalNextInstGelInstId() != null ) {
				if( rhs.getOptionalNextInstGelInstId() != null ) {
					if( ! getOptionalNextInstGelInstId().equals( rhs.getOptionalNextInstGelInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalNextInstGelInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubGelInstructionHPKey rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelCallByCacheIdxKey rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelCallBySeqIdxKey rhs ) {
			if( getOptionalSeqInstTenantId() != null ) {
				if( rhs.getOptionalSeqInstTenantId() != null ) {
					if( ! getOptionalSeqInstTenantId().equals( rhs.getOptionalSeqInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSeqInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalSeqInstGelCacheId() != null ) {
				if( rhs.getOptionalSeqInstGelCacheId() != null ) {
					if( ! getOptionalSeqInstGelCacheId().equals( rhs.getOptionalSeqInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSeqInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalSeqInstId() != null ) {
				if( rhs.getOptionalSeqInstId() != null ) {
					if( ! getOptionalSeqInstId().equals( rhs.getOptionalSeqInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSeqInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelCallByCallInstIdxKey rhs ) {
			if( getOptionalCallInstTenantId() != null ) {
				if( rhs.getOptionalCallInstTenantId() != null ) {
					if( ! getOptionalCallInstTenantId().equals( rhs.getOptionalCallInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalCallInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalCallInstGelCacheId() != null ) {
				if( rhs.getOptionalCallInstGelCacheId() != null ) {
					if( ! getOptionalCallInstGelCacheId().equals( rhs.getOptionalCallInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalCallInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalCallInstId() != null ) {
				if( rhs.getOptionalCallInstId() != null ) {
					if( ! getOptionalCallInstId().equals( rhs.getOptionalCallInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalCallInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelCallByPrevInstIdxKey rhs ) {
			if( getOptionalPrevInstTenantId() != null ) {
				if( rhs.getOptionalPrevInstTenantId() != null ) {
					if( ! getOptionalPrevInstTenantId().equals( rhs.getOptionalPrevInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalPrevInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalPrevInstGelCacheId() != null ) {
				if( rhs.getOptionalPrevInstGelCacheId() != null ) {
					if( ! getOptionalPrevInstGelCacheId().equals( rhs.getOptionalPrevInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalPrevInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalPrevInstGelInstId() != null ) {
				if( rhs.getOptionalPrevInstGelInstId() != null ) {
					if( ! getOptionalPrevInstGelInstId().equals( rhs.getOptionalPrevInstGelInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalPrevInstGelInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelCallByNextInstIdxKey rhs ) {
			if( getOptionalNextInstTenantId() != null ) {
				if( rhs.getOptionalNextInstTenantId() != null ) {
					if( ! getOptionalNextInstTenantId().equals( rhs.getOptionalNextInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalNextInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalNextInstGelCacheId() != null ) {
				if( rhs.getOptionalNextInstGelCacheId() != null ) {
					if( ! getOptionalNextInstGelCacheId().equals( rhs.getOptionalNextInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalNextInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalNextInstGelInstId() != null ) {
				if( rhs.getOptionalNextInstGelInstId() != null ) {
					if( ! getOptionalNextInstGelInstId().equals( rhs.getOptionalNextInstGelInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalNextInstGelInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else {
			boolean retval = super.equals( obj );
			return( retval );
		}
	}

	@Override
	public int hashCode() {
		int hashCode = super.hashCode();
		if( getOptionalSeqInstTenantId() != null ) {
			hashCode = hashCode + getOptionalSeqInstTenantId().hashCode();
		}
		if( getOptionalSeqInstGelCacheId() != null ) {
			hashCode = hashCode + getOptionalSeqInstGelCacheId().hashCode();
		}
		if( getOptionalSeqInstId() != null ) {
			hashCode = hashCode + getOptionalSeqInstId().hashCode();
		}
		if( getOptionalCallInstTenantId() != null ) {
			hashCode = hashCode + getOptionalCallInstTenantId().hashCode();
		}
		if( getOptionalCallInstGelCacheId() != null ) {
			hashCode = hashCode + getOptionalCallInstGelCacheId().hashCode();
		}
		if( getOptionalCallInstId() != null ) {
			hashCode = hashCode + getOptionalCallInstId().hashCode();
		}
		if( getOptionalPrevInstTenantId() != null ) {
			hashCode = hashCode + getOptionalPrevInstTenantId().hashCode();
		}
		if( getOptionalPrevInstGelCacheId() != null ) {
			hashCode = hashCode + getOptionalPrevInstGelCacheId().hashCode();
		}
		if( getOptionalPrevInstGelInstId() != null ) {
			hashCode = hashCode + getOptionalPrevInstGelInstId().hashCode();
		}
		if( getOptionalNextInstTenantId() != null ) {
			hashCode = hashCode + getOptionalNextInstTenantId().hashCode();
		}
		if( getOptionalNextInstGelCacheId() != null ) {
			hashCode = hashCode + getOptionalNextInstGelCacheId().hashCode();
		}
		if( getOptionalNextInstGelInstId() != null ) {
			hashCode = hashCode + getOptionalNextInstGelInstId().hashCode();
		}
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if( obj == null ) {
			return( -1 );
		}
		else if( obj instanceof IGiKbProtGelCall rhs ) {
			cmp = super.compareTo( rhs );
			if( cmp != 0 ) {
				return( cmp );
			}
			if( getOptionalSeqInstTenantId() != null ) {
				Long lhsSeqInstTenantId = getOptionalSeqInstTenantId();
				if( rhs.getOptionalSeqInstTenantId() != null ) {
					Long rhsSeqInstTenantId = rhs.getOptionalSeqInstTenantId();
					cmp = lhsSeqInstTenantId.compareTo( rhsSeqInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSeqInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSeqInstGelCacheId() != null ) {
				Long lhsSeqInstGelCacheId = getOptionalSeqInstGelCacheId();
				if( rhs.getOptionalSeqInstGelCacheId() != null ) {
					Long rhsSeqInstGelCacheId = rhs.getOptionalSeqInstGelCacheId();
					cmp = lhsSeqInstGelCacheId.compareTo( rhsSeqInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSeqInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSeqInstId() != null ) {
				Long lhsSeqInstId = getOptionalSeqInstId();
				if( rhs.getOptionalSeqInstId() != null ) {
					Long rhsSeqInstId = rhs.getOptionalSeqInstId();
					cmp = lhsSeqInstId.compareTo( rhsSeqInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSeqInstId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalCallInstTenantId() != null ) {
				Long lhsCallInstTenantId = getOptionalCallInstTenantId();
				if( rhs.getOptionalCallInstTenantId() != null ) {
					Long rhsCallInstTenantId = rhs.getOptionalCallInstTenantId();
					cmp = lhsCallInstTenantId.compareTo( rhsCallInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalCallInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalCallInstGelCacheId() != null ) {
				Long lhsCallInstGelCacheId = getOptionalCallInstGelCacheId();
				if( rhs.getOptionalCallInstGelCacheId() != null ) {
					Long rhsCallInstGelCacheId = rhs.getOptionalCallInstGelCacheId();
					cmp = lhsCallInstGelCacheId.compareTo( rhsCallInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalCallInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalCallInstId() != null ) {
				Long lhsCallInstId = getOptionalCallInstId();
				if( rhs.getOptionalCallInstId() != null ) {
					Long rhsCallInstId = rhs.getOptionalCallInstId();
					cmp = lhsCallInstId.compareTo( rhsCallInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalCallInstId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalPrevInstTenantId() != null ) {
				Long lhsPrevInstTenantId = getOptionalPrevInstTenantId();
				if( rhs.getOptionalPrevInstTenantId() != null ) {
					Long rhsPrevInstTenantId = rhs.getOptionalPrevInstTenantId();
					cmp = lhsPrevInstTenantId.compareTo( rhsPrevInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalPrevInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalPrevInstGelCacheId() != null ) {
				Long lhsPrevInstGelCacheId = getOptionalPrevInstGelCacheId();
				if( rhs.getOptionalPrevInstGelCacheId() != null ) {
					Long rhsPrevInstGelCacheId = rhs.getOptionalPrevInstGelCacheId();
					cmp = lhsPrevInstGelCacheId.compareTo( rhsPrevInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalPrevInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalPrevInstGelInstId() != null ) {
				Long lhsPrevInstGelInstId = getOptionalPrevInstGelInstId();
				if( rhs.getOptionalPrevInstGelInstId() != null ) {
					Long rhsPrevInstGelInstId = rhs.getOptionalPrevInstGelInstId();
					cmp = lhsPrevInstGelInstId.compareTo( rhsPrevInstGelInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalPrevInstGelInstId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalNextInstTenantId() != null ) {
				Long lhsNextInstTenantId = getOptionalNextInstTenantId();
				if( rhs.getOptionalNextInstTenantId() != null ) {
					Long rhsNextInstTenantId = rhs.getOptionalNextInstTenantId();
					cmp = lhsNextInstTenantId.compareTo( rhsNextInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalNextInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalNextInstGelCacheId() != null ) {
				Long lhsNextInstGelCacheId = getOptionalNextInstGelCacheId();
				if( rhs.getOptionalNextInstGelCacheId() != null ) {
					Long rhsNextInstGelCacheId = rhs.getOptionalNextInstGelCacheId();
					cmp = lhsNextInstGelCacheId.compareTo( rhsNextInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalNextInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalNextInstGelInstId() != null ) {
				Long lhsNextInstGelInstId = getOptionalNextInstGelInstId();
				if( rhs.getOptionalNextInstGelInstId() != null ) {
					Long rhsNextInstGelInstId = rhs.getOptionalNextInstGelInstId();
					cmp = lhsNextInstGelInstId.compareTo( rhsNextInstGelInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalNextInstGelInstId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
 		}
		else if( obj instanceof IGiKbProtGelInstructionHPKey rhs ) {
			if( getRequiredRevision() < rhs.getRequiredRevision() ) {
				return( -1 );
			}
			else if( getRequiredRevision() > rhs.getRequiredRevision() ) {
				return( 1 );
			}
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredGelCacheId() < rhs.getRequiredGelCacheId() ) {
				return( -1 );
			}
			else if( getRequiredGelCacheId() > rhs.getRequiredGelCacheId() ) {
				return( 1 );
			}
			if( getRequiredGelInstId() < rhs.getRequiredGelInstId() ) {
				return( -1 );
			}
			else if( getRequiredGelInstId() > rhs.getRequiredGelInstId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbProtGelCallH rhs ) {
			cmp = super.compareTo( rhs );
			if( cmp != 0 ) {
				return( cmp );
			}
			if( getOptionalSeqInstTenantId() != null ) {
				Long lhsSeqInstTenantId = getOptionalSeqInstTenantId();
				if( rhs.getOptionalSeqInstTenantId() != null ) {
					Long rhsSeqInstTenantId = rhs.getOptionalSeqInstTenantId();
					cmp = lhsSeqInstTenantId.compareTo( rhsSeqInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSeqInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSeqInstGelCacheId() != null ) {
				Long lhsSeqInstGelCacheId = getOptionalSeqInstGelCacheId();
				if( rhs.getOptionalSeqInstGelCacheId() != null ) {
					Long rhsSeqInstGelCacheId = rhs.getOptionalSeqInstGelCacheId();
					cmp = lhsSeqInstGelCacheId.compareTo( rhsSeqInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSeqInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSeqInstId() != null ) {
				Long lhsSeqInstId = getOptionalSeqInstId();
				if( rhs.getOptionalSeqInstId() != null ) {
					Long rhsSeqInstId = rhs.getOptionalSeqInstId();
					cmp = lhsSeqInstId.compareTo( rhsSeqInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSeqInstId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalCallInstTenantId() != null ) {
				Long lhsCallInstTenantId = getOptionalCallInstTenantId();
				if( rhs.getOptionalCallInstTenantId() != null ) {
					Long rhsCallInstTenantId = rhs.getOptionalCallInstTenantId();
					cmp = lhsCallInstTenantId.compareTo( rhsCallInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalCallInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalCallInstGelCacheId() != null ) {
				Long lhsCallInstGelCacheId = getOptionalCallInstGelCacheId();
				if( rhs.getOptionalCallInstGelCacheId() != null ) {
					Long rhsCallInstGelCacheId = rhs.getOptionalCallInstGelCacheId();
					cmp = lhsCallInstGelCacheId.compareTo( rhsCallInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalCallInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalCallInstId() != null ) {
				Long lhsCallInstId = getOptionalCallInstId();
				if( rhs.getOptionalCallInstId() != null ) {
					Long rhsCallInstId = rhs.getOptionalCallInstId();
					cmp = lhsCallInstId.compareTo( rhsCallInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalCallInstId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalPrevInstTenantId() != null ) {
				Long lhsPrevInstTenantId = getOptionalPrevInstTenantId();
				if( rhs.getOptionalPrevInstTenantId() != null ) {
					Long rhsPrevInstTenantId = rhs.getOptionalPrevInstTenantId();
					cmp = lhsPrevInstTenantId.compareTo( rhsPrevInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalPrevInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalPrevInstGelCacheId() != null ) {
				Long lhsPrevInstGelCacheId = getOptionalPrevInstGelCacheId();
				if( rhs.getOptionalPrevInstGelCacheId() != null ) {
					Long rhsPrevInstGelCacheId = rhs.getOptionalPrevInstGelCacheId();
					cmp = lhsPrevInstGelCacheId.compareTo( rhsPrevInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalPrevInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalPrevInstGelInstId() != null ) {
				Long lhsPrevInstGelInstId = getOptionalPrevInstGelInstId();
				if( rhs.getOptionalPrevInstGelInstId() != null ) {
					Long rhsPrevInstGelInstId = rhs.getOptionalPrevInstGelInstId();
					cmp = lhsPrevInstGelInstId.compareTo( rhsPrevInstGelInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalPrevInstGelInstId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalNextInstTenantId() != null ) {
				Long lhsNextInstTenantId = getOptionalNextInstTenantId();
				if( rhs.getOptionalNextInstTenantId() != null ) {
					Long rhsNextInstTenantId = rhs.getOptionalNextInstTenantId();
					cmp = lhsNextInstTenantId.compareTo( rhsNextInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalNextInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalNextInstGelCacheId() != null ) {
				Long lhsNextInstGelCacheId = getOptionalNextInstGelCacheId();
				if( rhs.getOptionalNextInstGelCacheId() != null ) {
					Long rhsNextInstGelCacheId = rhs.getOptionalNextInstGelCacheId();
					cmp = lhsNextInstGelCacheId.compareTo( rhsNextInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalNextInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalNextInstGelInstId() != null ) {
				Long lhsNextInstGelInstId = getOptionalNextInstGelInstId();
				if( rhs.getOptionalNextInstGelInstId() != null ) {
					Long rhsNextInstGelInstId = rhs.getOptionalNextInstGelInstId();
					cmp = lhsNextInstGelInstId.compareTo( rhsNextInstGelInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalNextInstGelInstId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbProtGelCallByCacheIdxKey rhs ) {
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredGelCacheId() < rhs.getRequiredGelCacheId() ) {
				return( -1 );
			}
			else if( getRequiredGelCacheId() > rhs.getRequiredGelCacheId() ) {
				return( 1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtGelCallBySeqIdxKey rhs ) {
			if( getOptionalSeqInstTenantId() != null ) {
				Long lhsSeqInstTenantId = getOptionalSeqInstTenantId();
				if( rhs.getOptionalSeqInstTenantId() != null ) {
					Long rhsSeqInstTenantId = rhs.getOptionalSeqInstTenantId();
					cmp = lhsSeqInstTenantId.compareTo( rhsSeqInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSeqInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSeqInstGelCacheId() != null ) {
				Long lhsSeqInstGelCacheId = getOptionalSeqInstGelCacheId();
				if( rhs.getOptionalSeqInstGelCacheId() != null ) {
					Long rhsSeqInstGelCacheId = rhs.getOptionalSeqInstGelCacheId();
					cmp = lhsSeqInstGelCacheId.compareTo( rhsSeqInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSeqInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSeqInstId() != null ) {
				Long lhsSeqInstId = getOptionalSeqInstId();
				if( rhs.getOptionalSeqInstId() != null ) {
					Long rhsSeqInstId = rhs.getOptionalSeqInstId();
					cmp = lhsSeqInstId.compareTo( rhsSeqInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSeqInstId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtGelCallByCallInstIdxKey rhs ) {
			if( getOptionalCallInstTenantId() != null ) {
				Long lhsCallInstTenantId = getOptionalCallInstTenantId();
				if( rhs.getOptionalCallInstTenantId() != null ) {
					Long rhsCallInstTenantId = rhs.getOptionalCallInstTenantId();
					cmp = lhsCallInstTenantId.compareTo( rhsCallInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalCallInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalCallInstGelCacheId() != null ) {
				Long lhsCallInstGelCacheId = getOptionalCallInstGelCacheId();
				if( rhs.getOptionalCallInstGelCacheId() != null ) {
					Long rhsCallInstGelCacheId = rhs.getOptionalCallInstGelCacheId();
					cmp = lhsCallInstGelCacheId.compareTo( rhsCallInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalCallInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalCallInstId() != null ) {
				Long lhsCallInstId = getOptionalCallInstId();
				if( rhs.getOptionalCallInstId() != null ) {
					Long rhsCallInstId = rhs.getOptionalCallInstId();
					cmp = lhsCallInstId.compareTo( rhsCallInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalCallInstId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtGelCallByPrevInstIdxKey rhs ) {
			if( getOptionalPrevInstTenantId() != null ) {
				Long lhsPrevInstTenantId = getOptionalPrevInstTenantId();
				if( rhs.getOptionalPrevInstTenantId() != null ) {
					Long rhsPrevInstTenantId = rhs.getOptionalPrevInstTenantId();
					cmp = lhsPrevInstTenantId.compareTo( rhsPrevInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalPrevInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalPrevInstGelCacheId() != null ) {
				Long lhsPrevInstGelCacheId = getOptionalPrevInstGelCacheId();
				if( rhs.getOptionalPrevInstGelCacheId() != null ) {
					Long rhsPrevInstGelCacheId = rhs.getOptionalPrevInstGelCacheId();
					cmp = lhsPrevInstGelCacheId.compareTo( rhsPrevInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalPrevInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalPrevInstGelInstId() != null ) {
				Long lhsPrevInstGelInstId = getOptionalPrevInstGelInstId();
				if( rhs.getOptionalPrevInstGelInstId() != null ) {
					Long rhsPrevInstGelInstId = rhs.getOptionalPrevInstGelInstId();
					cmp = lhsPrevInstGelInstId.compareTo( rhsPrevInstGelInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalPrevInstGelInstId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtGelCallByNextInstIdxKey rhs ) {
			if( getOptionalNextInstTenantId() != null ) {
				Long lhsNextInstTenantId = getOptionalNextInstTenantId();
				if( rhs.getOptionalNextInstTenantId() != null ) {
					Long rhsNextInstTenantId = rhs.getOptionalNextInstTenantId();
					cmp = lhsNextInstTenantId.compareTo( rhsNextInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalNextInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalNextInstGelCacheId() != null ) {
				Long lhsNextInstGelCacheId = getOptionalNextInstGelCacheId();
				if( rhs.getOptionalNextInstGelCacheId() != null ) {
					Long rhsNextInstGelCacheId = rhs.getOptionalNextInstGelCacheId();
					cmp = lhsNextInstGelCacheId.compareTo( rhsNextInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalNextInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalNextInstGelInstId() != null ) {
				Long lhsNextInstGelInstId = getOptionalNextInstGelInstId();
				if( rhs.getOptionalNextInstGelInstId() != null ) {
					Long rhsNextInstGelInstId = rhs.getOptionalNextInstGelInstId();
					cmp = lhsNextInstGelInstId.compareTo( rhsNextInstGelInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalNextInstGelInstId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubGelCall rhs ) {
			cmp = super.compareTo( rhs );
			if( cmp != 0 ) {
				return( cmp );
			}
			if( getOptionalSeqInstTenantId() != null ) {
				Long lhsSeqInstTenantId = getOptionalSeqInstTenantId();
				if( rhs.getOptionalSeqInstTenantId() != null ) {
					Long rhsSeqInstTenantId = rhs.getOptionalSeqInstTenantId();
					cmp = lhsSeqInstTenantId.compareTo( rhsSeqInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSeqInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSeqInstGelCacheId() != null ) {
				Long lhsSeqInstGelCacheId = getOptionalSeqInstGelCacheId();
				if( rhs.getOptionalSeqInstGelCacheId() != null ) {
					Long rhsSeqInstGelCacheId = rhs.getOptionalSeqInstGelCacheId();
					cmp = lhsSeqInstGelCacheId.compareTo( rhsSeqInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSeqInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSeqInstId() != null ) {
				Long lhsSeqInstId = getOptionalSeqInstId();
				if( rhs.getOptionalSeqInstId() != null ) {
					Long rhsSeqInstId = rhs.getOptionalSeqInstId();
					cmp = lhsSeqInstId.compareTo( rhsSeqInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSeqInstId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalCallInstTenantId() != null ) {
				Long lhsCallInstTenantId = getOptionalCallInstTenantId();
				if( rhs.getOptionalCallInstTenantId() != null ) {
					Long rhsCallInstTenantId = rhs.getOptionalCallInstTenantId();
					cmp = lhsCallInstTenantId.compareTo( rhsCallInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalCallInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalCallInstGelCacheId() != null ) {
				Long lhsCallInstGelCacheId = getOptionalCallInstGelCacheId();
				if( rhs.getOptionalCallInstGelCacheId() != null ) {
					Long rhsCallInstGelCacheId = rhs.getOptionalCallInstGelCacheId();
					cmp = lhsCallInstGelCacheId.compareTo( rhsCallInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalCallInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalCallInstId() != null ) {
				Long lhsCallInstId = getOptionalCallInstId();
				if( rhs.getOptionalCallInstId() != null ) {
					Long rhsCallInstId = rhs.getOptionalCallInstId();
					cmp = lhsCallInstId.compareTo( rhsCallInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalCallInstId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalPrevInstTenantId() != null ) {
				Long lhsPrevInstTenantId = getOptionalPrevInstTenantId();
				if( rhs.getOptionalPrevInstTenantId() != null ) {
					Long rhsPrevInstTenantId = rhs.getOptionalPrevInstTenantId();
					cmp = lhsPrevInstTenantId.compareTo( rhsPrevInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalPrevInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalPrevInstGelCacheId() != null ) {
				Long lhsPrevInstGelCacheId = getOptionalPrevInstGelCacheId();
				if( rhs.getOptionalPrevInstGelCacheId() != null ) {
					Long rhsPrevInstGelCacheId = rhs.getOptionalPrevInstGelCacheId();
					cmp = lhsPrevInstGelCacheId.compareTo( rhsPrevInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalPrevInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalPrevInstGelInstId() != null ) {
				Long lhsPrevInstGelInstId = getOptionalPrevInstGelInstId();
				if( rhs.getOptionalPrevInstGelInstId() != null ) {
					Long rhsPrevInstGelInstId = rhs.getOptionalPrevInstGelInstId();
					cmp = lhsPrevInstGelInstId.compareTo( rhsPrevInstGelInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalPrevInstGelInstId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalNextInstTenantId() != null ) {
				Long lhsNextInstTenantId = getOptionalNextInstTenantId();
				if( rhs.getOptionalNextInstTenantId() != null ) {
					Long rhsNextInstTenantId = rhs.getOptionalNextInstTenantId();
					cmp = lhsNextInstTenantId.compareTo( rhsNextInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalNextInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalNextInstGelCacheId() != null ) {
				Long lhsNextInstGelCacheId = getOptionalNextInstGelCacheId();
				if( rhs.getOptionalNextInstGelCacheId() != null ) {
					Long rhsNextInstGelCacheId = rhs.getOptionalNextInstGelCacheId();
					cmp = lhsNextInstGelCacheId.compareTo( rhsNextInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalNextInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalNextInstGelInstId() != null ) {
				Long lhsNextInstGelInstId = getOptionalNextInstGelInstId();
				if( rhs.getOptionalNextInstGelInstId() != null ) {
					Long rhsNextInstGelInstId = rhs.getOptionalNextInstGelInstId();
					cmp = lhsNextInstGelInstId.compareTo( rhsNextInstGelInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalNextInstGelInstId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbPubGelInstructionHPKey rhs ) {
			if( getRequiredRevision() < rhs.getRequiredRevision() ) {
				return( -1 );
			}
			else if( getRequiredRevision() > rhs.getRequiredRevision() ) {
				return( 1 );
			}
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredGelCacheId() < rhs.getRequiredGelCacheId() ) {
				return( -1 );
			}
			else if( getRequiredGelCacheId() > rhs.getRequiredGelCacheId() ) {
				return( 1 );
			}
			if( getRequiredGelInstId() < rhs.getRequiredGelInstId() ) {
				return( -1 );
			}
			else if( getRequiredGelInstId() > rhs.getRequiredGelInstId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbPubGelCallH rhs ) {
			cmp = super.compareTo( rhs );
			if( cmp != 0 ) {
				return( cmp );
			}
			if( getOptionalSeqInstTenantId() != null ) {
				Long lhsSeqInstTenantId = getOptionalSeqInstTenantId();
				if( rhs.getOptionalSeqInstTenantId() != null ) {
					Long rhsSeqInstTenantId = rhs.getOptionalSeqInstTenantId();
					cmp = lhsSeqInstTenantId.compareTo( rhsSeqInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSeqInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSeqInstGelCacheId() != null ) {
				Long lhsSeqInstGelCacheId = getOptionalSeqInstGelCacheId();
				if( rhs.getOptionalSeqInstGelCacheId() != null ) {
					Long rhsSeqInstGelCacheId = rhs.getOptionalSeqInstGelCacheId();
					cmp = lhsSeqInstGelCacheId.compareTo( rhsSeqInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSeqInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSeqInstId() != null ) {
				Long lhsSeqInstId = getOptionalSeqInstId();
				if( rhs.getOptionalSeqInstId() != null ) {
					Long rhsSeqInstId = rhs.getOptionalSeqInstId();
					cmp = lhsSeqInstId.compareTo( rhsSeqInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSeqInstId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalCallInstTenantId() != null ) {
				Long lhsCallInstTenantId = getOptionalCallInstTenantId();
				if( rhs.getOptionalCallInstTenantId() != null ) {
					Long rhsCallInstTenantId = rhs.getOptionalCallInstTenantId();
					cmp = lhsCallInstTenantId.compareTo( rhsCallInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalCallInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalCallInstGelCacheId() != null ) {
				Long lhsCallInstGelCacheId = getOptionalCallInstGelCacheId();
				if( rhs.getOptionalCallInstGelCacheId() != null ) {
					Long rhsCallInstGelCacheId = rhs.getOptionalCallInstGelCacheId();
					cmp = lhsCallInstGelCacheId.compareTo( rhsCallInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalCallInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalCallInstId() != null ) {
				Long lhsCallInstId = getOptionalCallInstId();
				if( rhs.getOptionalCallInstId() != null ) {
					Long rhsCallInstId = rhs.getOptionalCallInstId();
					cmp = lhsCallInstId.compareTo( rhsCallInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalCallInstId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalPrevInstTenantId() != null ) {
				Long lhsPrevInstTenantId = getOptionalPrevInstTenantId();
				if( rhs.getOptionalPrevInstTenantId() != null ) {
					Long rhsPrevInstTenantId = rhs.getOptionalPrevInstTenantId();
					cmp = lhsPrevInstTenantId.compareTo( rhsPrevInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalPrevInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalPrevInstGelCacheId() != null ) {
				Long lhsPrevInstGelCacheId = getOptionalPrevInstGelCacheId();
				if( rhs.getOptionalPrevInstGelCacheId() != null ) {
					Long rhsPrevInstGelCacheId = rhs.getOptionalPrevInstGelCacheId();
					cmp = lhsPrevInstGelCacheId.compareTo( rhsPrevInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalPrevInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalPrevInstGelInstId() != null ) {
				Long lhsPrevInstGelInstId = getOptionalPrevInstGelInstId();
				if( rhs.getOptionalPrevInstGelInstId() != null ) {
					Long rhsPrevInstGelInstId = rhs.getOptionalPrevInstGelInstId();
					cmp = lhsPrevInstGelInstId.compareTo( rhsPrevInstGelInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalPrevInstGelInstId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalNextInstTenantId() != null ) {
				Long lhsNextInstTenantId = getOptionalNextInstTenantId();
				if( rhs.getOptionalNextInstTenantId() != null ) {
					Long rhsNextInstTenantId = rhs.getOptionalNextInstTenantId();
					cmp = lhsNextInstTenantId.compareTo( rhsNextInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalNextInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalNextInstGelCacheId() != null ) {
				Long lhsNextInstGelCacheId = getOptionalNextInstGelCacheId();
				if( rhs.getOptionalNextInstGelCacheId() != null ) {
					Long rhsNextInstGelCacheId = rhs.getOptionalNextInstGelCacheId();
					cmp = lhsNextInstGelCacheId.compareTo( rhsNextInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalNextInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalNextInstGelInstId() != null ) {
				Long lhsNextInstGelInstId = getOptionalNextInstGelInstId();
				if( rhs.getOptionalNextInstGelInstId() != null ) {
					Long rhsNextInstGelInstId = rhs.getOptionalNextInstGelInstId();
					cmp = lhsNextInstGelInstId.compareTo( rhsNextInstGelInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalNextInstGelInstId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbPubGelCallByCacheIdxKey rhs ) {
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredGelCacheId() < rhs.getRequiredGelCacheId() ) {
				return( -1 );
			}
			else if( getRequiredGelCacheId() > rhs.getRequiredGelCacheId() ) {
				return( 1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubGelCallBySeqIdxKey rhs ) {
			if( getOptionalSeqInstTenantId() != null ) {
				Long lhsSeqInstTenantId = getOptionalSeqInstTenantId();
				if( rhs.getOptionalSeqInstTenantId() != null ) {
					Long rhsSeqInstTenantId = rhs.getOptionalSeqInstTenantId();
					cmp = lhsSeqInstTenantId.compareTo( rhsSeqInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSeqInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSeqInstGelCacheId() != null ) {
				Long lhsSeqInstGelCacheId = getOptionalSeqInstGelCacheId();
				if( rhs.getOptionalSeqInstGelCacheId() != null ) {
					Long rhsSeqInstGelCacheId = rhs.getOptionalSeqInstGelCacheId();
					cmp = lhsSeqInstGelCacheId.compareTo( rhsSeqInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSeqInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSeqInstId() != null ) {
				Long lhsSeqInstId = getOptionalSeqInstId();
				if( rhs.getOptionalSeqInstId() != null ) {
					Long rhsSeqInstId = rhs.getOptionalSeqInstId();
					cmp = lhsSeqInstId.compareTo( rhsSeqInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSeqInstId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubGelCallByCallInstIdxKey rhs ) {
			if( getOptionalCallInstTenantId() != null ) {
				Long lhsCallInstTenantId = getOptionalCallInstTenantId();
				if( rhs.getOptionalCallInstTenantId() != null ) {
					Long rhsCallInstTenantId = rhs.getOptionalCallInstTenantId();
					cmp = lhsCallInstTenantId.compareTo( rhsCallInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalCallInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalCallInstGelCacheId() != null ) {
				Long lhsCallInstGelCacheId = getOptionalCallInstGelCacheId();
				if( rhs.getOptionalCallInstGelCacheId() != null ) {
					Long rhsCallInstGelCacheId = rhs.getOptionalCallInstGelCacheId();
					cmp = lhsCallInstGelCacheId.compareTo( rhsCallInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalCallInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalCallInstId() != null ) {
				Long lhsCallInstId = getOptionalCallInstId();
				if( rhs.getOptionalCallInstId() != null ) {
					Long rhsCallInstId = rhs.getOptionalCallInstId();
					cmp = lhsCallInstId.compareTo( rhsCallInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalCallInstId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubGelCallByPrevInstIdxKey rhs ) {
			if( getOptionalPrevInstTenantId() != null ) {
				Long lhsPrevInstTenantId = getOptionalPrevInstTenantId();
				if( rhs.getOptionalPrevInstTenantId() != null ) {
					Long rhsPrevInstTenantId = rhs.getOptionalPrevInstTenantId();
					cmp = lhsPrevInstTenantId.compareTo( rhsPrevInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalPrevInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalPrevInstGelCacheId() != null ) {
				Long lhsPrevInstGelCacheId = getOptionalPrevInstGelCacheId();
				if( rhs.getOptionalPrevInstGelCacheId() != null ) {
					Long rhsPrevInstGelCacheId = rhs.getOptionalPrevInstGelCacheId();
					cmp = lhsPrevInstGelCacheId.compareTo( rhsPrevInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalPrevInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalPrevInstGelInstId() != null ) {
				Long lhsPrevInstGelInstId = getOptionalPrevInstGelInstId();
				if( rhs.getOptionalPrevInstGelInstId() != null ) {
					Long rhsPrevInstGelInstId = rhs.getOptionalPrevInstGelInstId();
					cmp = lhsPrevInstGelInstId.compareTo( rhsPrevInstGelInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalPrevInstGelInstId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubGelCallByNextInstIdxKey rhs ) {
			if( getOptionalNextInstTenantId() != null ) {
				Long lhsNextInstTenantId = getOptionalNextInstTenantId();
				if( rhs.getOptionalNextInstTenantId() != null ) {
					Long rhsNextInstTenantId = rhs.getOptionalNextInstTenantId();
					cmp = lhsNextInstTenantId.compareTo( rhsNextInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalNextInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalNextInstGelCacheId() != null ) {
				Long lhsNextInstGelCacheId = getOptionalNextInstGelCacheId();
				if( rhs.getOptionalNextInstGelCacheId() != null ) {
					Long rhsNextInstGelCacheId = rhs.getOptionalNextInstGelCacheId();
					cmp = lhsNextInstGelCacheId.compareTo( rhsNextInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalNextInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalNextInstGelInstId() != null ) {
				Long lhsNextInstGelInstId = getOptionalNextInstGelInstId();
				if( rhs.getOptionalNextInstGelInstId() != null ) {
					Long rhsNextInstGelInstId = rhs.getOptionalNextInstGelInstId();
					cmp = lhsNextInstGelInstId.compareTo( rhsNextInstGelInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalNextInstGelInstId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else {
			cmp = super.compareTo( obj );
			return( cmp );
		}
	}

	@Override
	public void set( IGiKbProtGelInstruction src ) {
		if( src instanceof GiKbProtBuffGelCall ) {
			setJustProtGelCall( (GiKbProtBuffGelCall)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"src",
				src,
				"GiKbProtBuffGelCall" );
		}
	}

	@Override
	public void setGelCall( IGiKbProtGelCall src ) {
		super.setGelInstruction( src );
		setJustProtOptionalParentSeqInst(src.getOptionalParentSeqInst());
		setJustProtOptionalLookupCallInst(src.getOptionalLookupCallInst());
		setJustProtOptionalLookupPrevInst(src.getOptionalLookupPrevInst());
		setJustProtOptionalLookupNextInst(src.getOptionalLookupNextInst());
		setJustProtOptionalSeqInstTenantId(src.getOptionalSeqInstTenantId());
		setJustProtOptionalSeqInstGelCacheId(src.getOptionalSeqInstGelCacheId());
		setJustProtOptionalSeqInstId(src.getOptionalSeqInstId());
		setJustProtOptionalCallInstTenantId(src.getOptionalCallInstTenantId());
		setJustProtOptionalCallInstGelCacheId(src.getOptionalCallInstGelCacheId());
		setJustProtOptionalCallInstId(src.getOptionalCallInstId());
		setJustProtOptionalPrevInstTenantId(src.getOptionalPrevInstTenantId());
		setJustProtOptionalPrevInstGelCacheId(src.getOptionalPrevInstGelCacheId());
		setJustProtOptionalPrevInstGelInstId(src.getOptionalPrevInstGelInstId());
		setJustProtOptionalNextInstTenantId(src.getOptionalNextInstTenantId());
		setJustProtOptionalNextInstGelCacheId(src.getOptionalNextInstGelCacheId());
		setJustProtOptionalNextInstGelInstId(src.getOptionalNextInstGelInstId());
	}

	@Override
	public void set( IGiKbProtGelInstructionH src ) {
		if( src instanceof IGiKbPubGelCallH ) {
			setGelCall( (IGiKbPubGelCallH)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
					"set",
					"src",
					src,
					"IGiKbPubGelCallH" );
		}
	}

	@Override
	public void setGelCall( IGiKbProtGelCallH src ) {
		super.setGelInstruction( src );
		setJustProtOptionalParentSeqInst(src.getOptionalParentSeqInst());
		setJustProtOptionalLookupCallInst(src.getOptionalLookupCallInst());
		setJustProtOptionalLookupPrevInst(src.getOptionalLookupPrevInst());
		setJustProtOptionalLookupNextInst(src.getOptionalLookupNextInst());
		setJustProtOptionalSeqInstTenantId(src.getOptionalSeqInstTenantId());
		setJustProtOptionalSeqInstGelCacheId(src.getOptionalSeqInstGelCacheId());
		setJustProtOptionalSeqInstId(src.getOptionalSeqInstId());
		setJustProtOptionalCallInstTenantId(src.getOptionalCallInstTenantId());
		setJustProtOptionalCallInstGelCacheId(src.getOptionalCallInstGelCacheId());
		setJustProtOptionalCallInstId(src.getOptionalCallInstId());
		setJustProtOptionalPrevInstTenantId(src.getOptionalPrevInstTenantId());
		setJustProtOptionalPrevInstGelCacheId(src.getOptionalPrevInstGelCacheId());
		setJustProtOptionalPrevInstGelInstId(src.getOptionalPrevInstGelInstId());
		setJustProtOptionalNextInstTenantId(src.getOptionalNextInstTenantId());
		setJustProtOptionalNextInstGelCacheId(src.getOptionalNextInstGelCacheId());
		setJustProtOptionalNextInstGelInstId(src.getOptionalNextInstGelInstId());
	}

	@Override
	public void set( IGiKbPubGelInstruction src ) {
		if( src instanceof GiKbPubProtBuffGelCall ) {
			setJustProtGelCall( (GiKbPubProtBuffGelCall)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"src",
				src,
				"GiKbPubProtBuffGelCall" );
		}
	}

	@Override
	public void setGelCall( IGiKbPubGelCall src ) {
		super.setGelInstruction( src );
		setJustProtOptionalParentSeqInst(src.getOptionalParentSeqInst());
		setJustProtOptionalLookupCallInst(src.getOptionalLookupCallInst());
		setJustProtOptionalLookupPrevInst(src.getOptionalLookupPrevInst());
		setJustProtOptionalLookupNextInst(src.getOptionalLookupNextInst());
		setJustProtOptionalSeqInstTenantId(src.getOptionalSeqInstTenantId());
		setJustProtOptionalSeqInstGelCacheId(src.getOptionalSeqInstGelCacheId());
		setJustProtOptionalSeqInstId(src.getOptionalSeqInstId());
		setJustProtOptionalCallInstTenantId(src.getOptionalCallInstTenantId());
		setJustProtOptionalCallInstGelCacheId(src.getOptionalCallInstGelCacheId());
		setJustProtOptionalCallInstId(src.getOptionalCallInstId());
		setJustProtOptionalPrevInstTenantId(src.getOptionalPrevInstTenantId());
		setJustProtOptionalPrevInstGelCacheId(src.getOptionalPrevInstGelCacheId());
		setJustProtOptionalPrevInstGelInstId(src.getOptionalPrevInstGelInstId());
		setJustProtOptionalNextInstTenantId(src.getOptionalNextInstTenantId());
		setJustProtOptionalNextInstGelCacheId(src.getOptionalNextInstGelCacheId());
		setJustProtOptionalNextInstGelInstId(src.getOptionalNextInstGelInstId());
	}

	@Override
	public void set( IGiKbPubGelInstructionH src ) {
		if( src instanceof IGiKbPubGelCallH ) {
			setGelCall( (IGiKbPubGelCallH)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
					"set",
					"src",
					src,
					"IGiKbPubGelCallH" );
		}
	}

	@Override
	public void setGelCall( IGiKbPubGelCallH src ) {
		super.setGelInstruction( src );
		setJustProtOptionalParentSeqInst(src.getOptionalParentSeqInst());
		setJustProtOptionalLookupCallInst(src.getOptionalLookupCallInst());
		setJustProtOptionalLookupPrevInst(src.getOptionalLookupPrevInst());
		setJustProtOptionalLookupNextInst(src.getOptionalLookupNextInst());
		setJustProtOptionalSeqInstTenantId(src.getOptionalSeqInstTenantId());
		setJustProtOptionalSeqInstGelCacheId(src.getOptionalSeqInstGelCacheId());
		setJustProtOptionalSeqInstId(src.getOptionalSeqInstId());
		setJustProtOptionalCallInstTenantId(src.getOptionalCallInstTenantId());
		setJustProtOptionalCallInstGelCacheId(src.getOptionalCallInstGelCacheId());
		setJustProtOptionalCallInstId(src.getOptionalCallInstId());
		setJustProtOptionalPrevInstTenantId(src.getOptionalPrevInstTenantId());
		setJustProtOptionalPrevInstGelCacheId(src.getOptionalPrevInstGelCacheId());
		setJustProtOptionalPrevInstGelInstId(src.getOptionalPrevInstGelInstId());
		setJustProtOptionalNextInstTenantId(src.getOptionalNextInstTenantId());
		setJustProtOptionalNextInstGelCacheId(src.getOptionalNextInstGelCacheId());
		setJustProtOptionalNextInstGelInstId(src.getOptionalNextInstGelInstId());
	}

	@Override
	public String getXmlAttrFragment() {
		String ret = super.getXmlAttrFragment()  + "\"" + Long.toString( getRequiredTenantId() ) + "\"" + "\"" + Long.toString( getRequiredGelCacheId() ) + "\"" + "\"" + Long.toString( getRequiredGelInstId() ) + "\"" + ( ( getOptionalSeqInstTenantId() == null ) ? "null" : "\"" + getOptionalSeqInstTenantId().toString() + "\"" ) + ( ( getOptionalSeqInstGelCacheId() == null ) ? "null" : "\"" + getOptionalSeqInstGelCacheId().toString() + "\"" ) + ( ( getOptionalSeqInstId() == null ) ? "null" : "\"" + getOptionalSeqInstId().toString() + "\"" ) + ( ( getOptionalCallInstTenantId() == null ) ? "null" : "\"" + getOptionalCallInstTenantId().toString() + "\"" ) + ( ( getOptionalCallInstGelCacheId() == null ) ? "null" : "\"" + getOptionalCallInstGelCacheId().toString() + "\"" ) + ( ( getOptionalCallInstId() == null ) ? "null" : "\"" + getOptionalCallInstId().toString() + "\"" ) + ( ( getOptionalPrevInstTenantId() == null ) ? "null" : "\"" + getOptionalPrevInstTenantId().toString() + "\"" ) + ( ( getOptionalPrevInstGelCacheId() == null ) ? "null" : "\"" + getOptionalPrevInstGelCacheId().toString() + "\"" ) + ( ( getOptionalPrevInstGelInstId() == null ) ? "null" : "\"" + getOptionalPrevInstGelInstId().toString() + "\"" ) + ( ( getOptionalNextInstTenantId() == null ) ? "null" : "\"" + getOptionalNextInstTenantId().toString() + "\"" ) + ( ( getOptionalNextInstGelCacheId() == null ) ? "null" : "\"" + getOptionalNextInstGelCacheId().toString() + "\"" ) + ( ( getOptionalNextInstGelInstId() == null ) ? "null" : "\"" + getOptionalNextInstGelInstId().toString() + "\"" );
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbProtBuffGelCall" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
