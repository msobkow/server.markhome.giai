
// Description: Java 25 in-memory RAM DbIO implementation for GelInstruction.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.gikb - Guided Intelligence Architecture Implementation v1.1.42 GiKB - Guided Intelligence Knowledge Base
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Knowledge Base definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
 *	
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *	
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *	
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *	
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *	
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.gikb.gikbram;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikb.buff.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;

/*
 *	GiKbRamGelInstructionTable in-memory RAM DbIO implementation
 *	for GelInstruction.
 */
public class GiKbRamGelInstructionTable
	implements IGiKbGelInstructionTable
{
	private IGiKbSchema schema;
	private Map< IGiKbGelInstructionPKey,
				GiKbBuffGelInstruction > dictByPKey
		= new HashMap< IGiKbGelInstructionPKey,
				GiKbBuffGelInstruction >();
	private Map< GiKbBuffGelInstructionByTenantIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelInstruction >> dictByTenantIdx
		= new HashMap< GiKbBuffGelInstructionByTenantIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelInstruction >>();
	private Map< GiKbBuffGelInstructionByGelCacheIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelInstruction >> dictByGelCacheIdx
		= new HashMap< GiKbBuffGelInstructionByGelCacheIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelInstruction >>();
	private Map< GiKbBuffGelInstructionByChainIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelInstruction >> dictByChainIdx
		= new HashMap< GiKbBuffGelInstructionByChainIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelInstruction >>();

	public GiKbRamGelInstructionTable( IGiKbSchema argSchema ) {
		schema = argSchema;
	}

	public GiKbBuffGelInstruction ensureRec(IGiKbGelInstruction rec) {
		return (((GiKbBuffGelInstructionFactoryService)(schema.getGiKbBuffFactory().getFactoryGelInstruction())).ensureRec(rec));
	}

	@Override
	public IGiKbGelInstruction createGelInstruction( IGiKbAuthorization Authorization,
		IGiKbGelInstruction iBuff )
	{
		final String S_ProcName = "createGelInstruction";
		
		GiKbBuffGelInstruction Buff = (GiKbBuffGelInstruction)ensureRec(iBuff);
		GiKbBuffGelInstructionPKey pkey = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		pkey.setRequiredTenantId(Buff.getRequiredTenantId());
		pkey.setRequiredTenantId(Buff.getRequiredTenantId());
		pkey.setRequiredGelCacheId(Buff.getRequiredGelCacheId());
		pkey.setRequiredTenantId( Buff.getRequiredTenantId() );
		pkey.setRequiredGelCacheId( Buff.getRequiredGelCacheId() );
		pkey.setRequiredGelInstId( schema.nextGelInstructionIdGen() );
		Buff.setRequiredOwnerTenant( pkey.getRequiredTenantId() );
		Buff.setRequiredContainerGelCache( pkey.getRequiredTenantId(),
			pkey.getRequiredGelCacheId() );
		Buff.setRequiredTenantId( pkey.getRequiredTenantId() );
		Buff.setRequiredGelCacheId( pkey.getRequiredGelCacheId() );
		Buff.setRequiredGelInstId( pkey.getRequiredGelInstId() );
		GiKbBuffGelInstructionByTenantIdxKey keyTenantIdx = (GiKbBuffGelInstructionByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		GiKbBuffGelInstructionByGelCacheIdxKey keyGelCacheIdx = (GiKbBuffGelInstructionByGelCacheIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		keyGelCacheIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		keyGelCacheIdx.setRequiredGelCacheId( Buff.getRequiredGelCacheId() );

		GiKbBuffGelInstructionByChainIdxKey keyChainIdx = (GiKbBuffGelInstructionByChainIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByChainIdxKey();
		keyChainIdx.setOptionalChainInstTenantId( Buff.getOptionalChainInstTenantId() );
		keyChainIdx.setOptionalChainInstGelCacheId( Buff.getOptionalChainInstGelCacheId() );
		keyChainIdx.setOptionalChainInstGelInstId( Buff.getOptionalChainInstGelInstId() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableTenant().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Owner",
						"Owner",
						"Tenant",
						"Tenant",
						"Tenant",
						"Tenant",
						null );
				}
			}
		}

		{
			boolean allNull = true;
			allNull = false;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableGelCache().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredGelCacheId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"Container",
						"GelCache",
						"GelCache",
						"GelCache",
						"GelCache",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelInstruction > subdictTenantIdx;
		if( dictByTenantIdx.containsKey( keyTenantIdx ) ) {
			subdictTenantIdx = dictByTenantIdx.get( keyTenantIdx );
		}
		else {
			subdictTenantIdx = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelInstruction >();
			dictByTenantIdx.put( keyTenantIdx, subdictTenantIdx );
		}
		subdictTenantIdx.put( pkey, Buff );

		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelInstruction > subdictGelCacheIdx;
		if( dictByGelCacheIdx.containsKey( keyGelCacheIdx ) ) {
			subdictGelCacheIdx = dictByGelCacheIdx.get( keyGelCacheIdx );
		}
		else {
			subdictGelCacheIdx = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelInstruction >();
			dictByGelCacheIdx.put( keyGelCacheIdx, subdictGelCacheIdx );
		}
		subdictGelCacheIdx.put( pkey, Buff );

		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelInstruction > subdictChainIdx;
		if( dictByChainIdx.containsKey( keyChainIdx ) ) {
			subdictChainIdx = dictByChainIdx.get( keyChainIdx );
		}
		else {
			subdictChainIdx = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelInstruction >();
			dictByChainIdx.put( keyChainIdx, subdictChainIdx );
		}
		subdictChainIdx.put( pkey, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbGelInstruction.CLASS_CODE) {
				GiKbBuffGelInstruction retbuff = ((GiKbBuffGelInstruction)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else if (classCode == IGiKbGelIterator.CLASS_CODE) {
				GiKbBuffGelIterator retbuff = ((GiKbBuffGelIterator)(schema.getGiKbBuffFactory().getFactoryGelIterator().newRec()));
				retbuff.set((IGiKbGelIterator)Buff);
				return( retbuff );
			}
			else if (classCode == IGiKbGelSpread.CLASS_CODE) {
				GiKbBuffGelSpread retbuff = ((GiKbBuffGelSpread)(schema.getGiKbBuffFactory().getFactoryGelSpread().newRec()));
				retbuff.set((IGiKbGelSpread)Buff);
				return( retbuff );
			}
			else if (classCode == IGiKbGelPop.CLASS_CODE) {
				GiKbBuffGelPop retbuff = ((GiKbBuffGelPop)(schema.getGiKbBuffFactory().getFactoryGelPop().newRec()));
				retbuff.set((IGiKbGelPop)Buff);
				return( retbuff );
			}
			else if (classCode == IGiKbGelPrefixLine.CLASS_CODE) {
				GiKbBuffGelPrefixLine retbuff = ((GiKbBuffGelPrefixLine)(schema.getGiKbBuffFactory().getFactoryGelPrefixLine().newRec()));
				retbuff.set((IGiKbGelPrefixLine)Buff);
				return( retbuff );
			}
			else if (classCode == IGiKbGelReference.CLASS_CODE) {
				GiKbBuffGelReference retbuff = ((GiKbBuffGelReference)(schema.getGiKbBuffFactory().getFactoryGelReference().newRec()));
				retbuff.set((IGiKbGelReference)Buff);
				return( retbuff );
			}
			else if (classCode == IGiKbGelCall.CLASS_CODE) {
				GiKbBuffGelCall retbuff = ((GiKbBuffGelCall)(schema.getGiKbBuffFactory().getFactoryGelCall().newRec()));
				retbuff.set((IGiKbGelCall)Buff);
				return( retbuff );
			}
			else if (classCode == IGiKbGelSequence.CLASS_CODE) {
				GiKbBuffGelSequence retbuff = ((GiKbBuffGelSequence)(schema.getGiKbBuffFactory().getFactoryGelSequence().newRec()));
				retbuff.set((IGiKbGelSequence)Buff);
				return( retbuff );
			}
			else if (classCode == IGiKbGelExecutable.CLASS_CODE) {
				GiKbBuffGelExecutable retbuff = ((GiKbBuffGelExecutable)(schema.getGiKbBuffFactory().getFactoryGelExecutable().newRec()));
				retbuff.set((IGiKbGelExecutable)Buff);
				return( retbuff );
			}
			else if (classCode == IGiKbGelSwitch.CLASS_CODE) {
				GiKbBuffGelSwitch retbuff = ((GiKbBuffGelSwitch)(schema.getGiKbBuffFactory().getFactoryGelSwitch().newRec()));
				retbuff.set((IGiKbGelSwitch)Buff);
				return( retbuff );
			}
			else if (classCode == IGiKbGelBoilerplate.CLASS_CODE) {
				GiKbBuffGelBoilerplate retbuff = ((GiKbBuffGelBoilerplate)(schema.getGiKbBuffFactory().getFactoryGelBoilerplate().newRec()));
				retbuff.set((IGiKbGelBoilerplate)Buff);
				return( retbuff );
			}
			else if (classCode == IGiKbGelError.CLASS_CODE) {
				GiKbBuffGelError retbuff = ((GiKbBuffGelError)(schema.getGiKbBuffFactory().getFactoryGelError().newRec()));
				retbuff.set((IGiKbGelError)Buff);
				return( retbuff );
			}
			else if (classCode == IGiKbGelBuiltin.CLASS_CODE) {
				GiKbBuffGelBuiltin retbuff = ((GiKbBuffGelBuiltin)(schema.getGiKbBuffFactory().getFactoryGelBuiltin().newRec()));
				retbuff.set((IGiKbGelBuiltin)Buff);
				return( retbuff );
			}
			else if (classCode == IGiKbGelConstrain.CLASS_CODE) {
				GiKbBuffGelConstrain retbuff = ((GiKbBuffGelConstrain)(schema.getGiKbBuffFactory().getFactoryGelConstrain().newRec()));
				retbuff.set((IGiKbGelConstrain)Buff);
				return( retbuff );
			}
			else if (classCode == IGiKbGelCounter.CLASS_CODE) {
				GiKbBuffGelCounter retbuff = ((GiKbBuffGelCounter)(schema.getGiKbBuffFactory().getFactoryGelCounter().newRec()));
				retbuff.set((IGiKbGelCounter)Buff);
				return( retbuff );
			}
			else if (classCode == IGiKbGelExpansion.CLASS_CODE) {
				GiKbBuffGelExpansion retbuff = ((GiKbBuffGelExpansion)(schema.getGiKbBuffFactory().getFactoryGelExpansion().newRec()));
				retbuff.set((IGiKbGelExpansion)Buff);
				return( retbuff );
			}
			else if (classCode == IGiKbGelModifier.CLASS_CODE) {
				GiKbBuffGelModifier retbuff = ((GiKbBuffGelModifier)(schema.getGiKbBuffFactory().getFactoryGelModifier().newRec()));
				retbuff.set((IGiKbGelModifier)Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbGelInstruction readDerived( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		{	$implCommaIJavaOptAtomType$ testTenantId = TenantId;
			if (testTenantId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testGelCacheId = GelCacheId;
			if (testGelCacheId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testGelInstId = GelInstId;
			if (testGelInstId == null) {
				return( null );
			}
		}
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		return( readDerived( Authorization, key ) );
	}

	public IGiKbGelInstruction readDerived( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readDerived";
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredGelCacheId( PKey.getRequiredGelCacheId() );
		key.setRequiredGelInstId( PKey.getRequiredGelInstId() );
		IGiKbGelInstruction buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelInstruction lockDerived( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "GiKbRamGelInstruction.lockDerived";
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredGelCacheId( PKey.getRequiredGelCacheId() );
		key.setRequiredGelInstId( PKey.getRequiredGelInstId() );
		IGiKbGelInstruction buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelInstruction[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamGelInstruction.readAllDerived";
		IGiKbGelInstruction[] retList = new IGiKbGelInstruction[ dictByPKey.values().size() ];
		Iterator< GiKbBuffGelInstruction > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbGelInstruction[] readDerivedByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readDerivedByTenantIdx";
		GiKbBuffGelInstructionByTenantIdxKey key = (GiKbBuffGelInstructionByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByTenantIdxKey();

		key.setRequiredTenantId( TenantId );
		IGiKbGelInstruction[] recArray;
		if( dictByTenantIdx.containsKey( key ) ) {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelInstruction > subdictTenantIdx
				= dictByTenantIdx.get( key );
			recArray = new IGiKbGelInstruction[ subdictTenantIdx.size() ];
			Iterator< GiKbBuffGelInstruction > iter = subdictTenantIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelInstruction > subdictTenantIdx
				= new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelInstruction >();
			dictByTenantIdx.put( key, subdictTenantIdx );
			recArray = new IGiKbGelInstruction[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGelInstruction[] readDerivedByGelCacheIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readDerivedByGelCacheIdx";
		GiKbBuffGelInstructionByGelCacheIdxKey key = (GiKbBuffGelInstructionByGelCacheIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByGelCacheIdxKey();

		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		IGiKbGelInstruction[] recArray;
		if( dictByGelCacheIdx.containsKey( key ) ) {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelInstruction > subdictGelCacheIdx
				= dictByGelCacheIdx.get( key );
			recArray = new IGiKbGelInstruction[ subdictGelCacheIdx.size() ];
			Iterator< GiKbBuffGelInstruction > iter = subdictGelCacheIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelInstruction > subdictGelCacheIdx
				= new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelInstruction >();
			dictByGelCacheIdx.put( key, subdictGelCacheIdx );
			recArray = new IGiKbGelInstruction[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGelInstruction[] readDerivedByChainIdx( IGiKbAuthorization Authorization,
		Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readDerivedByChainIdx";
		GiKbBuffGelInstructionByChainIdxKey key = (GiKbBuffGelInstructionByChainIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByChainIdxKey();

		key.setOptionalChainInstTenantId( ChainInstTenantId );
		key.setOptionalChainInstGelCacheId( ChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( ChainInstGelInstId );
		IGiKbGelInstruction[] recArray;
		if( dictByChainIdx.containsKey( key ) ) {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelInstruction > subdictChainIdx
				= dictByChainIdx.get( key );
			recArray = new IGiKbGelInstruction[ subdictChainIdx.size() ];
			Iterator< GiKbBuffGelInstruction > iter = subdictChainIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelInstruction > subdictChainIdx
				= new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelInstruction >();
			dictByChainIdx.put( key, subdictChainIdx );
			recArray = new IGiKbGelInstruction[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGelInstruction readDerivedByPIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readDerivedByPIdx() ";
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		IGiKbGelInstruction buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelInstruction readRec( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		return( readRec( Authorization, key ) );
	}

	@Override
	public IGiKbGelInstruction readRec( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRec";
		IGiKbGelInstruction buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbGelInstruction.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelInstruction lockRec( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbGelInstruction buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbGelInstruction.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelInstruction[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readAllRec";
		IGiKbGelInstruction buff;
		ArrayList<IGiKbGelInstruction> filteredList = new ArrayList<IGiKbGelInstruction>();
		IGiKbGelInstruction[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelInstruction[0] ) );
	}

	@Override
	public IGiKbGelInstruction readRecByPIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByPIdx() ";
		IGiKbGelInstruction buff = readDerivedByPIdx( Authorization,
			TenantId,
			GelCacheId,
			GelInstId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
			return( (IGiKbGelInstruction)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbGelInstruction[] readRecByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByTenantIdx() ";
		IGiKbGelInstruction buff;
		ArrayList<IGiKbGelInstruction> filteredList = new ArrayList<IGiKbGelInstruction>();
		IGiKbGelInstruction[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelInstruction)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelInstruction[0] ) );
	}

	@Override
	public IGiKbGelInstruction[] readRecByGelCacheIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByGelCacheIdx() ";
		IGiKbGelInstruction buff;
		ArrayList<IGiKbGelInstruction> filteredList = new ArrayList<IGiKbGelInstruction>();
		IGiKbGelInstruction[] buffList = readDerivedByGelCacheIdx( Authorization,
			TenantId,
			GelCacheId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelInstruction)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelInstruction[0] ) );
	}

	@Override
	public IGiKbGelInstruction[] readRecByChainIdx( IGiKbAuthorization Authorization,
		Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByChainIdx() ";
		IGiKbGelInstruction buff;
		ArrayList<IGiKbGelInstruction> filteredList = new ArrayList<IGiKbGelInstruction>();
		IGiKbGelInstruction[] buffList = readDerivedByChainIdx( Authorization,
			ChainInstTenantId,
			ChainInstGelCacheId,
			ChainInstGelInstId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelInstruction)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelInstruction[0] ) );
	}

	@Override
	public IGiKbGelInstruction updateGelInstruction( IGiKbAuthorization Authorization,
		IGiKbGelInstruction iBuff )
	{
		GiKbBuffGelInstruction Buff = (GiKbBuffGelInstruction)ensureRec(iBuff);
		GiKbBuffGelInstructionPKey pkey = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		pkey = (GiKbBuffGelInstructionPKey)Buff.getPKey();
		GiKbBuffGelInstruction existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateGelInstruction",
				"Existing record not found",
				"Existing record not found",
				"GelInstruction",
				"GelInstruction",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateGelInstruction",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		GiKbBuffGelInstructionByTenantIdxKey existingKeyTenantIdx = (GiKbBuffGelInstructionByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByTenantIdxKey();
		existingKeyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		GiKbBuffGelInstructionByTenantIdxKey newKeyTenantIdx = (GiKbBuffGelInstructionByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByTenantIdxKey();
		newKeyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		GiKbBuffGelInstructionByGelCacheIdxKey existingKeyGelCacheIdx = (GiKbBuffGelInstructionByGelCacheIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		existingKeyGelCacheIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		existingKeyGelCacheIdx.setRequiredGelCacheId( existing.getRequiredGelCacheId() );

		GiKbBuffGelInstructionByGelCacheIdxKey newKeyGelCacheIdx = (GiKbBuffGelInstructionByGelCacheIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		newKeyGelCacheIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		newKeyGelCacheIdx.setRequiredGelCacheId( Buff.getRequiredGelCacheId() );

		GiKbBuffGelInstructionByChainIdxKey existingKeyChainIdx = (GiKbBuffGelInstructionByChainIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByChainIdxKey();
		existingKeyChainIdx.setOptionalChainInstTenantId( existing.getOptionalChainInstTenantId() );
		existingKeyChainIdx.setOptionalChainInstGelCacheId( existing.getOptionalChainInstGelCacheId() );
		existingKeyChainIdx.setOptionalChainInstGelInstId( existing.getOptionalChainInstGelInstId() );

		GiKbBuffGelInstructionByChainIdxKey newKeyChainIdx = (GiKbBuffGelInstructionByChainIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByChainIdxKey();
		newKeyChainIdx.setOptionalChainInstTenantId( Buff.getOptionalChainInstTenantId() );
		newKeyChainIdx.setOptionalChainInstGelCacheId( Buff.getOptionalChainInstGelCacheId() );
		newKeyChainIdx.setOptionalChainInstGelInstId( Buff.getOptionalChainInstGelInstId() );

		// Check unique indexes

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableTenant().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateGelInstruction",
						"Owner",
						"Owner",
						"Tenant",
						"Tenant",
						"Tenant",
						"Tenant",
						null );
				}
			}
		}

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableGelCache().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredGelCacheId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateGelInstruction",
						"Container",
						"Container",
						"GelCache",
						"GelCache",
						"GelCache",
						"GelCache",
						null );
				}
			}
		}

		// Update is valid

		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelInstruction > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByTenantIdx.get( existingKeyTenantIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByTenantIdx.containsKey( newKeyTenantIdx ) ) {
			subdict = dictByTenantIdx.get( newKeyTenantIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelInstruction >();
			dictByTenantIdx.put( newKeyTenantIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByGelCacheIdx.get( existingKeyGelCacheIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByGelCacheIdx.containsKey( newKeyGelCacheIdx ) ) {
			subdict = dictByGelCacheIdx.get( newKeyGelCacheIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelInstruction >();
			dictByGelCacheIdx.put( newKeyGelCacheIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByChainIdx.get( existingKeyChainIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByChainIdx.containsKey( newKeyChainIdx ) ) {
			subdict = dictByChainIdx.get( newKeyChainIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelInstruction >();
			dictByChainIdx.put( newKeyChainIdx, subdict );
		}
		subdict.put( pkey, Buff );

		return(Buff);
	}

	@Override
	public void deleteGelInstruction( IGiKbAuthorization Authorization,
		IGiKbGelInstruction iBuff )
	{
		final String S_ProcName = "GiKbRamGelInstructionTable.deleteGelInstruction() ";
		GiKbBuffGelInstruction Buff = (GiKbBuffGelInstruction)ensureRec(iBuff);
		int classCode;
		GiKbBuffGelInstructionPKey pkey = (GiKbBuffGelInstructionPKey)(Buff.getPKey());
		GiKbBuffGelInstruction existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteGelInstruction",
				pkey );
		}
		GiKbBuffGelInstructionByTenantIdxKey keyTenantIdx = (GiKbBuffGelInstructionByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		GiKbBuffGelInstructionByGelCacheIdxKey keyGelCacheIdx = (GiKbBuffGelInstructionByGelCacheIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		keyGelCacheIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyGelCacheIdx.setRequiredGelCacheId( existing.getRequiredGelCacheId() );

		GiKbBuffGelInstructionByChainIdxKey keyChainIdx = (GiKbBuffGelInstructionByChainIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByChainIdxKey();
		keyChainIdx.setOptionalChainInstTenantId( existing.getOptionalChainInstTenantId() );
		keyChainIdx.setOptionalChainInstGelCacheId( existing.getOptionalChainInstGelCacheId() );
		keyChainIdx.setOptionalChainInstGelInstId( existing.getOptionalChainInstGelInstId() );

		// Validate reverse foreign keys

		if( schema.getTableGelIterator().readDerivedByPIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredGelCacheId(),
					existing.getRequiredGelInstId() ) != null )
		{
			throw new CFDependentsDetectedException( getClass(),
				"deleteGelInstruction",
				"Superclass",
				"Superclass",
				"SuperClass",
				"SuperClass",
				"GelIterator",
				"GelIterator",
				pkey );
		}

		if( schema.getTableGelSpread().readDerivedByPIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredGelCacheId(),
					existing.getRequiredGelInstId() ) != null )
		{
			throw new CFDependentsDetectedException( getClass(),
				"deleteGelInstruction",
				"Superclass",
				"Superclass",
				"SuperClass",
				"SuperClass",
				"GelSpread",
				"GelSpread",
				pkey );
		}

		if( schema.getTableGelPop().readDerivedByPIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredGelCacheId(),
					existing.getRequiredGelInstId() ) != null )
		{
			throw new CFDependentsDetectedException( getClass(),
				"deleteGelInstruction",
				"Superclass",
				"Superclass",
				"SuperClass",
				"SuperClass",
				"GelPop",
				"GelPop",
				pkey );
		}

		if( schema.getTableGelPrefixLine().readDerivedByPIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredGelCacheId(),
					existing.getRequiredGelInstId() ) != null )
		{
			throw new CFDependentsDetectedException( getClass(),
				"deleteGelInstruction",
				"Superclass",
				"Superclass",
				"SuperClass",
				"SuperClass",
				"GelPrefixLine",
				"GelPrefixLine",
				pkey );
		}

		if( schema.getTableGelReference().readDerivedByPIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredGelCacheId(),
					existing.getRequiredGelInstId() ) != null )
		{
			throw new CFDependentsDetectedException( getClass(),
				"deleteGelInstruction",
				"Superclass",
				"Superclass",
				"SuperClass",
				"SuperClass",
				"GelReference",
				"GelReference",
				pkey );
		}

		if( schema.getTableGelCall().readDerivedByPIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredGelCacheId(),
					existing.getRequiredGelInstId() ) != null )
		{
			throw new CFDependentsDetectedException( getClass(),
				"deleteGelInstruction",
				"Superclass",
				"Superclass",
				"SuperClass",
				"SuperClass",
				"GelCall",
				"GelCall",
				pkey );
		}

		if( schema.getTableGelSequence().readDerivedByPIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredGelCacheId(),
					existing.getRequiredGelInstId() ) != null )
		{
			throw new CFDependentsDetectedException( getClass(),
				"deleteGelInstruction",
				"Superclass",
				"Superclass",
				"SuperClass",
				"SuperClass",
				"GelSequence",
				"GelSequence",
				pkey );
		}

		if( schema.getTableGelSwitch().readDerivedByPIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredGelCacheId(),
					existing.getRequiredGelInstId() ) != null )
		{
			throw new CFDependentsDetectedException( getClass(),
				"deleteGelInstruction",
				"Superclass",
				"Superclass",
				"SuperClass",
				"SuperClass",
				"GelSwitch",
				"GelSwitch",
				pkey );
		}

		if( schema.getTableGelBoilerplate().readDerivedByPIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredGelCacheId(),
					existing.getRequiredGelInstId() ) != null )
		{
			throw new CFDependentsDetectedException( getClass(),
				"deleteGelInstruction",
				"Superclass",
				"Superclass",
				"SuperClass",
				"SuperClass",
				"GelBoilerplate",
				"GelBoilerplate",
				pkey );
		}

		if( schema.getTableGelBuiltin().readDerivedByPIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredGelCacheId(),
					existing.getRequiredGelInstId() ) != null )
		{
			throw new CFDependentsDetectedException( getClass(),
				"deleteGelInstruction",
				"Superclass",
				"Superclass",
				"SuperClass",
				"SuperClass",
				"GelBuiltin",
				"GelBuiltin",
				pkey );
		}

		if( schema.getTableGelConstrain().readDerivedByPIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredGelCacheId(),
					existing.getRequiredGelInstId() ) != null )
		{
			throw new CFDependentsDetectedException( getClass(),
				"deleteGelInstruction",
				"Superclass",
				"Superclass",
				"SuperClass",
				"SuperClass",
				"GelConstrain",
				"GelConstrain",
				pkey );
		}

		if( schema.getTableGelCounter().readDerivedByPIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredGelCacheId(),
					existing.getRequiredGelInstId() ) != null )
		{
			throw new CFDependentsDetectedException( getClass(),
				"deleteGelInstruction",
				"Superclass",
				"Superclass",
				"SuperClass",
				"SuperClass",
				"GelCounter",
				"GelCounter",
				pkey );
		}

		if( schema.getTableGelExpansion().readDerivedByPIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredGelCacheId(),
					existing.getRequiredGelInstId() ) != null )
		{
			throw new CFDependentsDetectedException( getClass(),
				"deleteGelInstruction",
				"Superclass",
				"Superclass",
				"SuperClass",
				"SuperClass",
				"GelExpansion",
				"GelExpansion",
				pkey );
		}

		if( schema.getTableGelModifier().readDerivedByPIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredGelCacheId(),
					existing.getRequiredGelInstId() ) != null )
		{
			throw new CFDependentsDetectedException( getClass(),
				"deleteGelInstruction",
				"Superclass",
				"Superclass",
				"SuperClass",
				"SuperClass",
				"GelModifier",
				"GelModifier",
				pkey );
		}

		// Delete is valid
		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelInstruction > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByTenantIdx.get( keyTenantIdx );
		subdict.remove( pkey );

		subdict = dictByGelCacheIdx.get( keyGelCacheIdx );
		subdict.remove( pkey );

		subdict = dictByChainIdx.get( keyChainIdx );
		subdict.remove( pkey );

	}
	@Override
	public void deleteGelInstructionByPIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		deleteGelInstructionByPIdx( Authorization, key );
	}

	@Override
	public void deleteGelInstructionByPIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "deleteGelInstructionByPIdx";
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredGelCacheId( PKey.getRequiredGelCacheId() );
		key.setRequiredGelInstId( PKey.getRequiredGelInstId() );
		GiKbBuffGelInstructionPKey argKey = key;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		GiKbBuffGelInstruction cur;
		LinkedList<GiKbBuffGelInstruction> matchSet = new LinkedList<GiKbBuffGelInstruction>();
		Iterator<GiKbBuffGelInstruction> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelInstruction> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelInstruction)(schema.getTableGelInstruction().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			int subClassCode = cur.getClassCode();
			if( IGiKbGelInstruction.CLASS_CODE == subClassCode ) {
				schema.getTableGelInstruction().deleteGelInstruction( Authorization, cur );
			}
			else if( IGiKbGelIterator.CLASS_CODE == subClassCode ) {
				schema.getTableGelIterator().deleteGelIterator( Authorization, (IGiKbGelIterator)cur );
			}
			else if( IGiKbGelSpread.CLASS_CODE == subClassCode ) {
				schema.getTableGelSpread().deleteGelSpread( Authorization, (IGiKbGelSpread)cur );
			}
			else if( IGiKbGelPop.CLASS_CODE == subClassCode ) {
				schema.getTableGelPop().deleteGelPop( Authorization, (IGiKbGelPop)cur );
			}
			else if( IGiKbGelPrefixLine.CLASS_CODE == subClassCode ) {
				schema.getTableGelPrefixLine().deleteGelPrefixLine( Authorization, (IGiKbGelPrefixLine)cur );
			}
			else if( IGiKbGelReference.CLASS_CODE == subClassCode ) {
				schema.getTableGelReference().deleteGelReference( Authorization, (IGiKbGelReference)cur );
			}
			else if( IGiKbGelCall.CLASS_CODE == subClassCode ) {
				schema.getTableGelCall().deleteGelCall( Authorization, (IGiKbGelCall)cur );
			}
			else if( IGiKbGelSequence.CLASS_CODE == subClassCode ) {
				schema.getTableGelSequence().deleteGelSequence( Authorization, (IGiKbGelSequence)cur );
			}
			else if( IGiKbGelExecutable.CLASS_CODE == subClassCode ) {
				schema.getTableGelExecutable().deleteGelExecutable( Authorization, (IGiKbGelExecutable)cur );
			}
			else if( IGiKbGelSwitch.CLASS_CODE == subClassCode ) {
				schema.getTableGelSwitch().deleteGelSwitch( Authorization, (IGiKbGelSwitch)cur );
			}
			else if( IGiKbGelBoilerplate.CLASS_CODE == subClassCode ) {
				schema.getTableGelBoilerplate().deleteGelBoilerplate( Authorization, (IGiKbGelBoilerplate)cur );
			}
			else if( IGiKbGelError.CLASS_CODE == subClassCode ) {
				schema.getTableGelError().deleteGelError( Authorization, (IGiKbGelError)cur );
			}
			else if( IGiKbGelBuiltin.CLASS_CODE == subClassCode ) {
				schema.getTableGelBuiltin().deleteGelBuiltin( Authorization, (IGiKbGelBuiltin)cur );
			}
			else if( IGiKbGelConstrain.CLASS_CODE == subClassCode ) {
				schema.getTableGelConstrain().deleteGelConstrain( Authorization, (IGiKbGelConstrain)cur );
			}
			else if( IGiKbGelCounter.CLASS_CODE == subClassCode ) {
				schema.getTableGelCounter().deleteGelCounter( Authorization, (IGiKbGelCounter)cur );
			}
			else if( IGiKbGelExpansion.CLASS_CODE == subClassCode ) {
				schema.getTableGelExpansion().deleteGelExpansion( Authorization, (IGiKbGelExpansion)cur );
			}
			else if( IGiKbGelModifier.CLASS_CODE == subClassCode ) {
				schema.getTableGelModifier().deleteGelModifier( Authorization, (IGiKbGelModifier)cur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-by-suffix-class-walker-", (Integer)subClassCode, "Classcode not recognized: " + Integer.toString(subClassCode));
			}
		}
	}

	@Override
	public void deleteGelInstructionByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		GiKbBuffGelInstructionByTenantIdxKey key = (GiKbBuffGelInstructionByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteGelInstructionByTenantIdx( Authorization, key );
	}

	@Override
	public void deleteGelInstructionByTenantIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByTenantIdxKey argKey )
	{
		final String S_ProcName = "deleteGelInstructionByTenantIdx";
		GiKbBuffGelInstruction cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelInstruction> matchSet = new LinkedList<GiKbBuffGelInstruction>();
		Iterator<GiKbBuffGelInstruction> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelInstruction> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelInstruction)(schema.getTableGelInstruction().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			int subClassCode = cur.getClassCode();
			if( IGiKbGelInstruction.CLASS_CODE == subClassCode ) {
				schema.getTableGelInstruction().deleteGelInstruction( Authorization, cur );
			}
			else if( IGiKbGelIterator.CLASS_CODE == subClassCode ) {
				schema.getTableGelIterator().deleteGelIterator( Authorization, (IGiKbGelIterator)cur );
			}
			else if( IGiKbGelSpread.CLASS_CODE == subClassCode ) {
				schema.getTableGelSpread().deleteGelSpread( Authorization, (IGiKbGelSpread)cur );
			}
			else if( IGiKbGelPop.CLASS_CODE == subClassCode ) {
				schema.getTableGelPop().deleteGelPop( Authorization, (IGiKbGelPop)cur );
			}
			else if( IGiKbGelPrefixLine.CLASS_CODE == subClassCode ) {
				schema.getTableGelPrefixLine().deleteGelPrefixLine( Authorization, (IGiKbGelPrefixLine)cur );
			}
			else if( IGiKbGelReference.CLASS_CODE == subClassCode ) {
				schema.getTableGelReference().deleteGelReference( Authorization, (IGiKbGelReference)cur );
			}
			else if( IGiKbGelCall.CLASS_CODE == subClassCode ) {
				schema.getTableGelCall().deleteGelCall( Authorization, (IGiKbGelCall)cur );
			}
			else if( IGiKbGelSequence.CLASS_CODE == subClassCode ) {
				schema.getTableGelSequence().deleteGelSequence( Authorization, (IGiKbGelSequence)cur );
			}
			else if( IGiKbGelExecutable.CLASS_CODE == subClassCode ) {
				schema.getTableGelExecutable().deleteGelExecutable( Authorization, (IGiKbGelExecutable)cur );
			}
			else if( IGiKbGelSwitch.CLASS_CODE == subClassCode ) {
				schema.getTableGelSwitch().deleteGelSwitch( Authorization, (IGiKbGelSwitch)cur );
			}
			else if( IGiKbGelBoilerplate.CLASS_CODE == subClassCode ) {
				schema.getTableGelBoilerplate().deleteGelBoilerplate( Authorization, (IGiKbGelBoilerplate)cur );
			}
			else if( IGiKbGelError.CLASS_CODE == subClassCode ) {
				schema.getTableGelError().deleteGelError( Authorization, (IGiKbGelError)cur );
			}
			else if( IGiKbGelBuiltin.CLASS_CODE == subClassCode ) {
				schema.getTableGelBuiltin().deleteGelBuiltin( Authorization, (IGiKbGelBuiltin)cur );
			}
			else if( IGiKbGelConstrain.CLASS_CODE == subClassCode ) {
				schema.getTableGelConstrain().deleteGelConstrain( Authorization, (IGiKbGelConstrain)cur );
			}
			else if( IGiKbGelCounter.CLASS_CODE == subClassCode ) {
				schema.getTableGelCounter().deleteGelCounter( Authorization, (IGiKbGelCounter)cur );
			}
			else if( IGiKbGelExpansion.CLASS_CODE == subClassCode ) {
				schema.getTableGelExpansion().deleteGelExpansion( Authorization, (IGiKbGelExpansion)cur );
			}
			else if( IGiKbGelModifier.CLASS_CODE == subClassCode ) {
				schema.getTableGelModifier().deleteGelModifier( Authorization, (IGiKbGelModifier)cur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-by-suffix-class-walker-", (Integer)subClassCode, "Classcode not recognized: " + Integer.toString(subClassCode));
			}
		}
	}

	@Override
	public void deleteGelInstructionByGelCacheIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId )
	{
		GiKbBuffGelInstructionByGelCacheIdxKey key = (GiKbBuffGelInstructionByGelCacheIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredGelCacheId( argGelCacheId );
		deleteGelInstructionByGelCacheIdx( Authorization, key );
	}

	@Override
	public void deleteGelInstructionByGelCacheIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByGelCacheIdxKey argKey )
	{
		final String S_ProcName = "deleteGelInstructionByGelCacheIdx";
		GiKbBuffGelInstruction cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelInstruction> matchSet = new LinkedList<GiKbBuffGelInstruction>();
		Iterator<GiKbBuffGelInstruction> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelInstruction> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelInstruction)(schema.getTableGelInstruction().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			int subClassCode = cur.getClassCode();
			if( IGiKbGelInstruction.CLASS_CODE == subClassCode ) {
				schema.getTableGelInstruction().deleteGelInstruction( Authorization, cur );
			}
			else if( IGiKbGelIterator.CLASS_CODE == subClassCode ) {
				schema.getTableGelIterator().deleteGelIterator( Authorization, (IGiKbGelIterator)cur );
			}
			else if( IGiKbGelSpread.CLASS_CODE == subClassCode ) {
				schema.getTableGelSpread().deleteGelSpread( Authorization, (IGiKbGelSpread)cur );
			}
			else if( IGiKbGelPop.CLASS_CODE == subClassCode ) {
				schema.getTableGelPop().deleteGelPop( Authorization, (IGiKbGelPop)cur );
			}
			else if( IGiKbGelPrefixLine.CLASS_CODE == subClassCode ) {
				schema.getTableGelPrefixLine().deleteGelPrefixLine( Authorization, (IGiKbGelPrefixLine)cur );
			}
			else if( IGiKbGelReference.CLASS_CODE == subClassCode ) {
				schema.getTableGelReference().deleteGelReference( Authorization, (IGiKbGelReference)cur );
			}
			else if( IGiKbGelCall.CLASS_CODE == subClassCode ) {
				schema.getTableGelCall().deleteGelCall( Authorization, (IGiKbGelCall)cur );
			}
			else if( IGiKbGelSequence.CLASS_CODE == subClassCode ) {
				schema.getTableGelSequence().deleteGelSequence( Authorization, (IGiKbGelSequence)cur );
			}
			else if( IGiKbGelExecutable.CLASS_CODE == subClassCode ) {
				schema.getTableGelExecutable().deleteGelExecutable( Authorization, (IGiKbGelExecutable)cur );
			}
			else if( IGiKbGelSwitch.CLASS_CODE == subClassCode ) {
				schema.getTableGelSwitch().deleteGelSwitch( Authorization, (IGiKbGelSwitch)cur );
			}
			else if( IGiKbGelBoilerplate.CLASS_CODE == subClassCode ) {
				schema.getTableGelBoilerplate().deleteGelBoilerplate( Authorization, (IGiKbGelBoilerplate)cur );
			}
			else if( IGiKbGelError.CLASS_CODE == subClassCode ) {
				schema.getTableGelError().deleteGelError( Authorization, (IGiKbGelError)cur );
			}
			else if( IGiKbGelBuiltin.CLASS_CODE == subClassCode ) {
				schema.getTableGelBuiltin().deleteGelBuiltin( Authorization, (IGiKbGelBuiltin)cur );
			}
			else if( IGiKbGelConstrain.CLASS_CODE == subClassCode ) {
				schema.getTableGelConstrain().deleteGelConstrain( Authorization, (IGiKbGelConstrain)cur );
			}
			else if( IGiKbGelCounter.CLASS_CODE == subClassCode ) {
				schema.getTableGelCounter().deleteGelCounter( Authorization, (IGiKbGelCounter)cur );
			}
			else if( IGiKbGelExpansion.CLASS_CODE == subClassCode ) {
				schema.getTableGelExpansion().deleteGelExpansion( Authorization, (IGiKbGelExpansion)cur );
			}
			else if( IGiKbGelModifier.CLASS_CODE == subClassCode ) {
				schema.getTableGelModifier().deleteGelModifier( Authorization, (IGiKbGelModifier)cur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-by-suffix-class-walker-", (Integer)subClassCode, "Classcode not recognized: " + Integer.toString(subClassCode));
			}
		}
	}

	@Override
	public void deleteGelInstructionByChainIdx( IGiKbAuthorization Authorization,
		Long argChainInstTenantId,
		Long argChainInstGelCacheId,
		Long argChainInstGelInstId )
	{
		GiKbBuffGelInstructionByChainIdxKey key = (GiKbBuffGelInstructionByChainIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByChainIdxKey();
		key.setOptionalChainInstTenantId( argChainInstTenantId );
		key.setOptionalChainInstGelCacheId( argChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( argChainInstGelInstId );
		deleteGelInstructionByChainIdx( Authorization, key );
	}

	@Override
	public void deleteGelInstructionByChainIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByChainIdxKey argKey )
	{
		final String S_ProcName = "deleteGelInstructionByChainIdx";
		GiKbBuffGelInstruction cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalChainInstTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalChainInstGelCacheId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalChainInstGelInstId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelInstruction> matchSet = new LinkedList<GiKbBuffGelInstruction>();
		Iterator<GiKbBuffGelInstruction> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelInstruction> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelInstruction)(schema.getTableGelInstruction().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			int subClassCode = cur.getClassCode();
			if( IGiKbGelInstruction.CLASS_CODE == subClassCode ) {
				schema.getTableGelInstruction().deleteGelInstruction( Authorization, cur );
			}
			else if( IGiKbGelIterator.CLASS_CODE == subClassCode ) {
				schema.getTableGelIterator().deleteGelIterator( Authorization, (IGiKbGelIterator)cur );
			}
			else if( IGiKbGelSpread.CLASS_CODE == subClassCode ) {
				schema.getTableGelSpread().deleteGelSpread( Authorization, (IGiKbGelSpread)cur );
			}
			else if( IGiKbGelPop.CLASS_CODE == subClassCode ) {
				schema.getTableGelPop().deleteGelPop( Authorization, (IGiKbGelPop)cur );
			}
			else if( IGiKbGelPrefixLine.CLASS_CODE == subClassCode ) {
				schema.getTableGelPrefixLine().deleteGelPrefixLine( Authorization, (IGiKbGelPrefixLine)cur );
			}
			else if( IGiKbGelReference.CLASS_CODE == subClassCode ) {
				schema.getTableGelReference().deleteGelReference( Authorization, (IGiKbGelReference)cur );
			}
			else if( IGiKbGelCall.CLASS_CODE == subClassCode ) {
				schema.getTableGelCall().deleteGelCall( Authorization, (IGiKbGelCall)cur );
			}
			else if( IGiKbGelSequence.CLASS_CODE == subClassCode ) {
				schema.getTableGelSequence().deleteGelSequence( Authorization, (IGiKbGelSequence)cur );
			}
			else if( IGiKbGelExecutable.CLASS_CODE == subClassCode ) {
				schema.getTableGelExecutable().deleteGelExecutable( Authorization, (IGiKbGelExecutable)cur );
			}
			else if( IGiKbGelSwitch.CLASS_CODE == subClassCode ) {
				schema.getTableGelSwitch().deleteGelSwitch( Authorization, (IGiKbGelSwitch)cur );
			}
			else if( IGiKbGelBoilerplate.CLASS_CODE == subClassCode ) {
				schema.getTableGelBoilerplate().deleteGelBoilerplate( Authorization, (IGiKbGelBoilerplate)cur );
			}
			else if( IGiKbGelError.CLASS_CODE == subClassCode ) {
				schema.getTableGelError().deleteGelError( Authorization, (IGiKbGelError)cur );
			}
			else if( IGiKbGelBuiltin.CLASS_CODE == subClassCode ) {
				schema.getTableGelBuiltin().deleteGelBuiltin( Authorization, (IGiKbGelBuiltin)cur );
			}
			else if( IGiKbGelConstrain.CLASS_CODE == subClassCode ) {
				schema.getTableGelConstrain().deleteGelConstrain( Authorization, (IGiKbGelConstrain)cur );
			}
			else if( IGiKbGelCounter.CLASS_CODE == subClassCode ) {
				schema.getTableGelCounter().deleteGelCounter( Authorization, (IGiKbGelCounter)cur );
			}
			else if( IGiKbGelExpansion.CLASS_CODE == subClassCode ) {
				schema.getTableGelExpansion().deleteGelExpansion( Authorization, (IGiKbGelExpansion)cur );
			}
			else if( IGiKbGelModifier.CLASS_CODE == subClassCode ) {
				schema.getTableGelModifier().deleteGelModifier( Authorization, (IGiKbGelModifier)cur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-by-suffix-class-walker-", (Integer)subClassCode, "Classcode not recognized: " + Integer.toString(subClassCode));
			}
		}
	}
}
