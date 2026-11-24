
// Description: Java 25 Factory service implementation for GelInstruction buffers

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
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;

/*
 *	Java 25 Factory service implementation for GelInstruction buffers.
 */
@Service("gikb11BuffGelInstructionFactoryService")
public class GiKbBuffGelInstructionFactoryService
	implements IGiKbGelInstructionFactory
{
	public GiKbBuffGelInstructionFactoryService() {
	}

    @Override
    public IGiKbGelInstructionPKey newPKey() {
        IGiKbGelInstructionPKey pkey =
            new GiKbBuffGelInstructionPKey();
        return( pkey );
    }

	public GiKbBuffGelInstructionPKey ensurePKey(IGiKbGelInstructionPKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelInstructionPKey) {
			return( (GiKbBuffGelInstructionPKey)key );
		}
		else {
			GiKbBuffGelInstructionPKey mapped = new GiKbBuffGelInstructionPKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredGelCacheId( key.getRequiredGelCacheId() );
			mapped.setRequiredGelInstId( key.getRequiredGelInstId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelInstructionHPKey newHPKey() {
		IGiKbGelInstructionHPKey hpkey =
			new GiKbBuffGelInstructionHPKey();
		return( hpkey );
	}

	public GiKbBuffGelInstructionHPKey ensureHPKey(IGiKbGelInstructionHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbBuffGelInstructionHPKey) {
			return( (GiKbBuffGelInstructionHPKey)key );
		}
		else {
			GiKbBuffGelInstructionHPKey mapped = new GiKbBuffGelInstructionHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredGelCacheId( key.getRequiredGelCacheId() );
			mapped.setRequiredGelInstId( key.getRequiredGelInstId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelInstructionByTenantIdxKey newByTenantIdxKey() {
		IGiKbGelInstructionByTenantIdxKey key =
			new GiKbBuffGelInstructionByTenantIdxKey();
		return( key );
	}

	public GiKbBuffGelInstructionByTenantIdxKey ensureByTenantIdxKey(IGiKbGelInstructionByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelInstructionByTenantIdxKey) {
			return( (GiKbBuffGelInstructionByTenantIdxKey)key );
		}
		else {
			GiKbBuffGelInstructionByTenantIdxKey mapped = new GiKbBuffGelInstructionByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelInstructionByGelCacheIdxKey newByGelCacheIdxKey() {
		IGiKbGelInstructionByGelCacheIdxKey key =
			new GiKbBuffGelInstructionByGelCacheIdxKey();
		return( key );
	}

	public GiKbBuffGelInstructionByGelCacheIdxKey ensureByGelCacheIdxKey(IGiKbGelInstructionByGelCacheIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelInstructionByGelCacheIdxKey) {
			return( (GiKbBuffGelInstructionByGelCacheIdxKey)key );
		}
		else {
			GiKbBuffGelInstructionByGelCacheIdxKey mapped = new GiKbBuffGelInstructionByGelCacheIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredGelCacheId( key.getRequiredGelCacheId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelInstructionByChainIdxKey newByChainIdxKey() {
		IGiKbGelInstructionByChainIdxKey key =
			new GiKbBuffGelInstructionByChainIdxKey();
		return( key );
	}

	public GiKbBuffGelInstructionByChainIdxKey ensureByChainIdxKey(IGiKbGelInstructionByChainIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelInstructionByChainIdxKey) {
			return( (GiKbBuffGelInstructionByChainIdxKey)key );
		}
		else {
			GiKbBuffGelInstructionByChainIdxKey mapped = new GiKbBuffGelInstructionByChainIdxKey();
			mapped.setOptionalChainInstTenantId( key.getOptionalChainInstTenantId() );
			mapped.setOptionalChainInstGelCacheId( key.getOptionalChainInstGelCacheId() );
			mapped.setOptionalChainInstGelInstId( key.getOptionalChainInstGelInstId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelInstruction newRec() {
		IGiKbGelInstruction rec =
			new GiKbBuffGelInstruction();
		return( rec );
	}

	public GiKbBuffGelInstruction ensureRec(IGiKbGelInstruction rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbBuffGelInstruction) {
			return ((GiKbBuffGelInstruction)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IGiKbGelInstruction.CLASS_CODE: {
					GiKbBuffGelInstruction mapped = new GiKbBuffGelInstruction();
					mapped.set(rec);
					return(mapped); }
				case IGiKbGelIterator.CLASS_CODE: {
					GiKbBuffGelIterator mapped = new GiKbBuffGelIterator();
					mapped.set((IGiKbGelIterator)rec);
					return(mapped); }
				case IGiKbGelSpread.CLASS_CODE: {
					GiKbBuffGelSpread mapped = new GiKbBuffGelSpread();
					mapped.set((IGiKbGelSpread)rec);
					return(mapped); }
				case IGiKbGelPop.CLASS_CODE: {
					GiKbBuffGelPop mapped = new GiKbBuffGelPop();
					mapped.set((IGiKbGelPop)rec);
					return(mapped); }
				case IGiKbGelPrefixLine.CLASS_CODE: {
					GiKbBuffGelPrefixLine mapped = new GiKbBuffGelPrefixLine();
					mapped.set((IGiKbGelPrefixLine)rec);
					return(mapped); }
				case IGiKbGelReference.CLASS_CODE: {
					GiKbBuffGelReference mapped = new GiKbBuffGelReference();
					mapped.set((IGiKbGelReference)rec);
					return(mapped); }
				case IGiKbGelCall.CLASS_CODE: {
					GiKbBuffGelCall mapped = new GiKbBuffGelCall();
					mapped.set((IGiKbGelCall)rec);
					return(mapped); }
				case IGiKbGelSequence.CLASS_CODE: {
					GiKbBuffGelSequence mapped = new GiKbBuffGelSequence();
					mapped.set((IGiKbGelSequence)rec);
					return(mapped); }
				case IGiKbGelExecutable.CLASS_CODE: {
					GiKbBuffGelExecutable mapped = new GiKbBuffGelExecutable();
					mapped.set((IGiKbGelExecutable)rec);
					return(mapped); }
				case IGiKbGelSwitch.CLASS_CODE: {
					GiKbBuffGelSwitch mapped = new GiKbBuffGelSwitch();
					mapped.set((IGiKbGelSwitch)rec);
					return(mapped); }
				case IGiKbGelBoilerplate.CLASS_CODE: {
					GiKbBuffGelBoilerplate mapped = new GiKbBuffGelBoilerplate();
					mapped.set((IGiKbGelBoilerplate)rec);
					return(mapped); }
				case IGiKbGelError.CLASS_CODE: {
					GiKbBuffGelError mapped = new GiKbBuffGelError();
					mapped.set((IGiKbGelError)rec);
					return(mapped); }
				case IGiKbGelBuiltin.CLASS_CODE: {
					GiKbBuffGelBuiltin mapped = new GiKbBuffGelBuiltin();
					mapped.set((IGiKbGelBuiltin)rec);
					return(mapped); }
				case IGiKbGelConstrain.CLASS_CODE: {
					GiKbBuffGelConstrain mapped = new GiKbBuffGelConstrain();
					mapped.set((IGiKbGelConstrain)rec);
					return(mapped); }
				case IGiKbGelCounter.CLASS_CODE: {
					GiKbBuffGelCounter mapped = new GiKbBuffGelCounter();
					mapped.set((IGiKbGelCounter)rec);
					return(mapped); }
				case IGiKbGelExpansion.CLASS_CODE: {
					GiKbBuffGelExpansion mapped = new GiKbBuffGelExpansion();
					mapped.set((IGiKbGelExpansion)rec);
					return(mapped); }
				case IGiKbGelModifier.CLASS_CODE: {
					GiKbBuffGelModifier mapped = new GiKbBuffGelModifier();
					mapped.set((IGiKbGelModifier)rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelInstruction",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelInstruction");
			}
		}
	}

	@Override
	public IGiKbGelInstructionH newHRec() {
		IGiKbGelInstructionH hrec =
			new GiKbBuffGelInstructionH();
		return( hrec );
	}

	public GiKbBuffGelInstructionH ensureHRec(IGiKbGelInstructionH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbBuffGelInstructionH) {
			return ((GiKbBuffGelInstructionH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IGiKbGelInstruction.CLASS_CODE: {
					GiKbBuffGelInstructionH mapped = new GiKbBuffGelInstructionH();
					mapped.set(hrec);
					return(mapped); }
				case IGiKbGelIterator.CLASS_CODE: {
					GiKbBuffGelIteratorH mapped = new GiKbBuffGelIteratorH();
					mapped.set((IGiKbGelIteratorH)hrec);
					return(mapped); }
				case IGiKbGelSpread.CLASS_CODE: {
					GiKbBuffGelSpreadH mapped = new GiKbBuffGelSpreadH();
					mapped.set((IGiKbGelSpreadH)hrec);
					return(mapped); }
				case IGiKbGelPop.CLASS_CODE: {
					GiKbBuffGelPopH mapped = new GiKbBuffGelPopH();
					mapped.set((IGiKbGelPopH)hrec);
					return(mapped); }
				case IGiKbGelPrefixLine.CLASS_CODE: {
					GiKbBuffGelPrefixLineH mapped = new GiKbBuffGelPrefixLineH();
					mapped.set((IGiKbGelPrefixLineH)hrec);
					return(mapped); }
				case IGiKbGelReference.CLASS_CODE: {
					GiKbBuffGelReferenceH mapped = new GiKbBuffGelReferenceH();
					mapped.set((IGiKbGelReferenceH)hrec);
					return(mapped); }
				case IGiKbGelCall.CLASS_CODE: {
					GiKbBuffGelCallH mapped = new GiKbBuffGelCallH();
					mapped.set((IGiKbGelCallH)hrec);
					return(mapped); }
				case IGiKbGelSequence.CLASS_CODE: {
					GiKbBuffGelSequenceH mapped = new GiKbBuffGelSequenceH();
					mapped.set((IGiKbGelSequenceH)hrec);
					return(mapped); }
				case IGiKbGelExecutable.CLASS_CODE: {
					GiKbBuffGelExecutableH mapped = new GiKbBuffGelExecutableH();
					mapped.set((IGiKbGelExecutableH)hrec);
					return(mapped); }
				case IGiKbGelSwitch.CLASS_CODE: {
					GiKbBuffGelSwitchH mapped = new GiKbBuffGelSwitchH();
					mapped.set((IGiKbGelSwitchH)hrec);
					return(mapped); }
				case IGiKbGelBoilerplate.CLASS_CODE: {
					GiKbBuffGelBoilerplateH mapped = new GiKbBuffGelBoilerplateH();
					mapped.set((IGiKbGelBoilerplateH)hrec);
					return(mapped); }
				case IGiKbGelError.CLASS_CODE: {
					GiKbBuffGelErrorH mapped = new GiKbBuffGelErrorH();
					mapped.set((IGiKbGelErrorH)hrec);
					return(mapped); }
				case IGiKbGelBuiltin.CLASS_CODE: {
					GiKbBuffGelBuiltinH mapped = new GiKbBuffGelBuiltinH();
					mapped.set((IGiKbGelBuiltinH)hrec);
					return(mapped); }
				case IGiKbGelConstrain.CLASS_CODE: {
					GiKbBuffGelConstrainH mapped = new GiKbBuffGelConstrainH();
					mapped.set((IGiKbGelConstrainH)hrec);
					return(mapped); }
				case IGiKbGelCounter.CLASS_CODE: {
					GiKbBuffGelCounterH mapped = new GiKbBuffGelCounterH();
					mapped.set((IGiKbGelCounterH)hrec);
					return(mapped); }
				case IGiKbGelExpansion.CLASS_CODE: {
					GiKbBuffGelExpansionH mapped = new GiKbBuffGelExpansionH();
					mapped.set((IGiKbGelExpansionH)hrec);
					return(mapped); }
				case IGiKbGelModifier.CLASS_CODE: {
					GiKbBuffGelModifierH mapped = new GiKbBuffGelModifierH();
					mapped.set((IGiKbGelModifierH)hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelInstruction",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelInstruction");
			}
		}
	}
}
