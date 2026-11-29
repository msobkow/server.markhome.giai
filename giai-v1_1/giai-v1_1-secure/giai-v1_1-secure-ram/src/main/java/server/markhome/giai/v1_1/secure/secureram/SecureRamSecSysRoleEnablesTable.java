
// Description: Java 25 in-memory RAM DbIO implementation for SecSysRoleEnables.

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.busmodel - Guided Intelligence Architecture Implementation v1.1.42 BusModel - Business Model
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Business Model definition and implementation.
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

package server.markhome.giai.v1_1.secure.secureram;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;
import server.markhome.giai.v1_1.secure.secure.buff.*;
import server.markhome.giai.v1_1.internet.internet.buff.*;
import server.markhome.giai.v1_1.busmodel.busmodel.buff.*;
import server.markhome.giai.v1_1.secure.secureobj.*;
import server.markhome.giai.v1_1.internet.internetobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelobj.*;

/*
 *	SecureRamSecSysRoleEnablesTable in-memory RAM DbIO implementation
 *	for SecSysRoleEnables.
 */
public class SecureRamSecSysRoleEnablesTable
	implements ISecureSecSysRoleEnablesTable
{
	private ISecureSchema schema;
	private Map< ISecureSecSysRoleEnablesPKey,
				SecureBuffSecSysRoleEnables > dictByPKey
		= new HashMap< ISecureSecSysRoleEnablesPKey,
				SecureBuffSecSysRoleEnables >();
	private Map< SecureBuffSecSysRoleEnablesBySysRoleIdxKey,
				Map< SecureBuffSecSysRoleEnablesPKey,
					SecureBuffSecSysRoleEnables >> dictBySysRoleIdx
		= new HashMap< SecureBuffSecSysRoleEnablesBySysRoleIdxKey,
				Map< SecureBuffSecSysRoleEnablesPKey,
					SecureBuffSecSysRoleEnables >>();
	private Map< SecureBuffSecSysRoleEnablesByNameIdxKey,
				Map< SecureBuffSecSysRoleEnablesPKey,
					SecureBuffSecSysRoleEnables >> dictByNameIdx
		= new HashMap< SecureBuffSecSysRoleEnablesByNameIdxKey,
				Map< SecureBuffSecSysRoleEnablesPKey,
					SecureBuffSecSysRoleEnables >>();

	public SecureRamSecSysRoleEnablesTable( ISecureSchema argSchema ) {
		schema = argSchema;
	}

	public SecureBuffSecSysRoleEnables ensureRec(ISecureSecSysRoleEnables rec) {
		return (((SecureBuffSecSysRoleEnablesFactoryService)(schema.getSecureBuffFactory().getFactorySecSysRoleEnables())).ensureRec(rec));
	}

	@Override
	public ISecureSecSysRoleEnables createSecSysRoleEnables( ISecureAuthorization Authorization,
		ISecureSecSysRoleEnables iBuff )
	{
		final String S_ProcName = "createSecSysRoleEnables";
		
		SecureBuffSecSysRoleEnables Buff = (SecureBuffSecSysRoleEnables)ensureRec(iBuff);
		SecureBuffSecSysRoleEnablesPKey pkey = (SecureBuffSecSysRoleEnablesPKey)(schema.getSecureBuffFactory().getFactorySecSysRoleEnables().newPKey());
		pkey.setRequiredSecSysRoleId(Buff.getRequiredSecSysRoleId());
		pkey.setRequiredEnableName(Buff.getRequiredEnableName());
		pkey.setRequiredSecSysRoleId( Buff.getRequiredSecSysRoleId() );
		pkey.setRequiredEnableName( Buff.getRequiredEnableName() );
		Buff.setRequiredContainerSysRole( pkey.getRequiredSecSysRoleId() );
		Buff.setRequiredParentEnableGroup( pkey.getRequiredEnableName() );
		Buff.setRequiredSecSysRoleId( pkey.getRequiredSecSysRoleId() );
		Buff.setRequiredEnableName( pkey.getRequiredEnableName() );
		SecureBuffSecSysRoleEnablesBySysRoleIdxKey keySysRoleIdx = (SecureBuffSecSysRoleEnablesBySysRoleIdxKey)schema.getSecureBuffFactory().getFactorySecSysRoleEnables().newBySysRoleIdxKey();
		keySysRoleIdx.setRequiredSecSysRoleId( Buff.getRequiredSecSysRoleId() );

		SecureBuffSecSysRoleEnablesByNameIdxKey keyNameIdx = (SecureBuffSecSysRoleEnablesByNameIdxKey)schema.getSecureBuffFactory().getFactorySecSysRoleEnables().newByNameIdxKey();
		keyNameIdx.setRequiredEnableName( Buff.getRequiredEnableName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableSecSysRole().readDerivedByIdIdx( Authorization,
						Buff.getRequiredSecSysRoleId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"Container",
						"SecSysRoleEnablesSysRole",
						"SecSysRoleEnablesSysRole",
						"SecSysRole",
						"SecSysRole",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< SecureBuffSecSysRoleEnablesPKey, SecureBuffSecSysRoleEnables > subdictSysRoleIdx;
		if( dictBySysRoleIdx.containsKey( keySysRoleIdx ) ) {
			subdictSysRoleIdx = dictBySysRoleIdx.get( keySysRoleIdx );
		}
		else {
			subdictSysRoleIdx = new HashMap< SecureBuffSecSysRoleEnablesPKey, SecureBuffSecSysRoleEnables >();
			dictBySysRoleIdx.put( keySysRoleIdx, subdictSysRoleIdx );
		}
		subdictSysRoleIdx.put( pkey, Buff );

		Map< SecureBuffSecSysRoleEnablesPKey, SecureBuffSecSysRoleEnables > subdictNameIdx;
		if( dictByNameIdx.containsKey( keyNameIdx ) ) {
			subdictNameIdx = dictByNameIdx.get( keyNameIdx );
		}
		else {
			subdictNameIdx = new HashMap< SecureBuffSecSysRoleEnablesPKey, SecureBuffSecSysRoleEnables >();
			dictByNameIdx.put( keyNameIdx, subdictNameIdx );
		}
		subdictNameIdx.put( pkey, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == ISecureSecSysRoleEnables.CLASS_CODE) {
				SecureBuffSecSysRoleEnables retbuff = ((SecureBuffSecSysRoleEnables)(schema.getSecureBuffFactory().getFactorySecSysRoleEnables().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public ISecureSecSysRoleEnables readDerived( ISecureAuthorization Authorization,
		ICFKeyHash256 SecSysRoleId,
		String EnableName )
	{
		{	$implCommaIJavaOptAtomType$ testSecSysRoleId = SecSysRoleId;
			if (testSecSysRoleId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testEnableName = EnableName;
			if (testEnableName == null) {
				return( null );
			}
		}
		SecureBuffSecSysRoleEnablesPKey key = (SecureBuffSecSysRoleEnablesPKey)(schema.getSecureBuffFactory().getFactorySecSysRoleEnables().newPKey());
		key.setRequiredSecSysRoleId( SecSysRoleId );
		key.setRequiredEnableName( EnableName );
		return( readDerived( Authorization, key ) );
	}

	public ISecureSecSysRoleEnables readDerived( ISecureAuthorization Authorization,
		ISecureSecSysRoleEnablesPKey PKey )
	{
		final String S_ProcName = "SecureRamSecSysRoleEnables.readDerived";
		SecureBuffSecSysRoleEnablesPKey key = (SecureBuffSecSysRoleEnablesPKey)(schema.getSecureBuffFactory().getFactorySecSysRoleEnables().newPKey());
		key.setRequiredSecSysRoleId( PKey.getRequiredSecSysRoleId() );
		key.setRequiredEnableName( PKey.getRequiredEnableName() );
		ISecureSecSysRoleEnables buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureSecSysRoleEnables lockDerived( ISecureAuthorization Authorization,
		ISecureSecSysRoleEnablesPKey PKey )
	{
		final String S_ProcName = "SecureRamSecSysRoleEnables.lockDerived";
		SecureBuffSecSysRoleEnablesPKey key = (SecureBuffSecSysRoleEnablesPKey)(schema.getSecureBuffFactory().getFactorySecSysRoleEnables().newPKey());
		key.setRequiredSecSysRoleId( PKey.getRequiredSecSysRoleId() );
		key.setRequiredEnableName( PKey.getRequiredEnableName() );
		ISecureSecSysRoleEnables buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureSecSysRoleEnables[] readAllDerived( ISecureAuthorization Authorization ) {
		final String S_ProcName = "SecureRamSecSysRoleEnables.readAllDerived";
		ISecureSecSysRoleEnables[] retList = new ISecureSecSysRoleEnables[ dictByPKey.values().size() ];
		Iterator< SecureBuffSecSysRoleEnables > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public ISecureSecSysRoleEnables[] readDerivedBySysRoleIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 SecSysRoleId )
	{
		final String S_ProcName = "SecureRamSecSysRoleEnables.readDerivedBySysRoleIdx";
		SecureBuffSecSysRoleEnablesBySysRoleIdxKey key = (SecureBuffSecSysRoleEnablesBySysRoleIdxKey)schema.getSecureBuffFactory().getFactorySecSysRoleEnables().newBySysRoleIdxKey();

		key.setRequiredSecSysRoleId( SecSysRoleId );
		ISecureSecSysRoleEnables[] recArray;
		if( dictBySysRoleIdx.containsKey( key ) ) {
			Map< SecureBuffSecSysRoleEnablesPKey, SecureBuffSecSysRoleEnables > subdictSysRoleIdx
				= dictBySysRoleIdx.get( key );
			recArray = new ISecureSecSysRoleEnables[ subdictSysRoleIdx.size() ];
			Iterator< SecureBuffSecSysRoleEnables > iter = subdictSysRoleIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< SecureBuffSecSysRoleEnablesPKey, SecureBuffSecSysRoleEnables > subdictSysRoleIdx
				= new HashMap< SecureBuffSecSysRoleEnablesPKey, SecureBuffSecSysRoleEnables >();
			dictBySysRoleIdx.put( key, subdictSysRoleIdx );
			recArray = new ISecureSecSysRoleEnables[0];
		}
		return( recArray );
	}

	@Override
	public ISecureSecSysRoleEnables[] readDerivedByNameIdx( ISecureAuthorization Authorization,
		String EnableName )
	{
		final String S_ProcName = "SecureRamSecSysRoleEnables.readDerivedByNameIdx";
		SecureBuffSecSysRoleEnablesByNameIdxKey key = (SecureBuffSecSysRoleEnablesByNameIdxKey)schema.getSecureBuffFactory().getFactorySecSysRoleEnables().newByNameIdxKey();

		key.setRequiredEnableName( EnableName );
		ISecureSecSysRoleEnables[] recArray;
		if( dictByNameIdx.containsKey( key ) ) {
			Map< SecureBuffSecSysRoleEnablesPKey, SecureBuffSecSysRoleEnables > subdictNameIdx
				= dictByNameIdx.get( key );
			recArray = new ISecureSecSysRoleEnables[ subdictNameIdx.size() ];
			Iterator< SecureBuffSecSysRoleEnables > iter = subdictNameIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< SecureBuffSecSysRoleEnablesPKey, SecureBuffSecSysRoleEnables > subdictNameIdx
				= new HashMap< SecureBuffSecSysRoleEnablesPKey, SecureBuffSecSysRoleEnables >();
			dictByNameIdx.put( key, subdictNameIdx );
			recArray = new ISecureSecSysRoleEnables[0];
		}
		return( recArray );
	}

	@Override
	public ISecureSecSysRoleEnables readDerivedByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 SecSysRoleId,
		String EnableName )
	{
		final String S_ProcName = "SecureRamSecSysRoleEnables.readDerivedByIdIdx() ";
		SecureBuffSecSysRoleEnablesPKey key = (SecureBuffSecSysRoleEnablesPKey)(schema.getSecureBuffFactory().getFactorySecSysRoleEnables().newPKey());
		key.setRequiredSecSysRoleId( SecSysRoleId );
		key.setRequiredEnableName( EnableName );
		ISecureSecSysRoleEnables buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureSecSysRoleEnables readRec( ISecureAuthorization Authorization,
		ICFKeyHash256 SecSysRoleId,
		String EnableName )
	{
		SecureBuffSecSysRoleEnablesPKey key = (SecureBuffSecSysRoleEnablesPKey)(schema.getSecureBuffFactory().getFactorySecSysRoleEnables().newPKey());
		key.setRequiredSecSysRoleId( SecSysRoleId );
		key.setRequiredEnableName( EnableName );
		return( readRec( Authorization, key ) );
	}

	@Override
	public ISecureSecSysRoleEnables readRec( ISecureAuthorization Authorization,
		ISecureSecSysRoleEnablesPKey PKey )
	{
		final String S_ProcName = "SecureRamSecSysRoleEnables.readRec";
		ISecureSecSysRoleEnables buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != ISecureSecSysRoleEnables.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureSecSysRoleEnables lockRec( ISecureAuthorization Authorization,
		ISecureSecSysRoleEnablesPKey PKey )
	{
		final String S_ProcName = "lockRec";
		ISecureSecSysRoleEnables buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != ISecureSecSysRoleEnables.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureSecSysRoleEnables[] readAllRec( ISecureAuthorization Authorization )
	{
		final String S_ProcName = "SecureRamSecSysRoleEnables.readAllRec";
		ISecureSecSysRoleEnables buff;
		ArrayList<ISecureSecSysRoleEnables> filteredList = new ArrayList<ISecureSecSysRoleEnables>();
		ISecureSecSysRoleEnables[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == ISecureSecSysRoleEnables.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new ISecureSecSysRoleEnables[0] ) );
	}

	@Override
	public ISecureSecSysRoleEnables readRecByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 SecSysRoleId,
		String EnableName )
	{
		final String S_ProcName = "SecureRamSecSysRoleEnables.readRecByIdIdx() ";
		ISecureSecSysRoleEnables buff = readDerivedByIdIdx( Authorization,
			SecSysRoleId,
			EnableName );
		if( ( buff != null ) && ( buff.getClassCode() == ISecureSecSysRoleEnables.CLASS_CODE ) ) {
			return( (ISecureSecSysRoleEnables)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public ISecureSecSysRoleEnables[] readRecBySysRoleIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 SecSysRoleId )
	{
		final String S_ProcName = "SecureRamSecSysRoleEnables.readRecBySysRoleIdx() ";
		ISecureSecSysRoleEnables buff;
		ArrayList<ISecureSecSysRoleEnables> filteredList = new ArrayList<ISecureSecSysRoleEnables>();
		ISecureSecSysRoleEnables[] buffList = readDerivedBySysRoleIdx( Authorization,
			SecSysRoleId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == ISecureSecSysRoleEnables.CLASS_CODE ) ) {
				filteredList.add( (ISecureSecSysRoleEnables)buff );
			}
		}
		return( filteredList.toArray( new ISecureSecSysRoleEnables[0] ) );
	}

	@Override
	public ISecureSecSysRoleEnables[] readRecByNameIdx( ISecureAuthorization Authorization,
		String EnableName )
	{
		final String S_ProcName = "SecureRamSecSysRoleEnables.readRecByNameIdx() ";
		ISecureSecSysRoleEnables buff;
		ArrayList<ISecureSecSysRoleEnables> filteredList = new ArrayList<ISecureSecSysRoleEnables>();
		ISecureSecSysRoleEnables[] buffList = readDerivedByNameIdx( Authorization,
			EnableName );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == ISecureSecSysRoleEnables.CLASS_CODE ) ) {
				filteredList.add( (ISecureSecSysRoleEnables)buff );
			}
		}
		return( filteredList.toArray( new ISecureSecSysRoleEnables[0] ) );
	}

	@Override
	public ISecureSecSysRoleEnables updateSecSysRoleEnables( ISecureAuthorization Authorization,
		ISecureSecSysRoleEnables iBuff )
	{
		SecureBuffSecSysRoleEnables Buff = (SecureBuffSecSysRoleEnables)ensureRec(iBuff);
		SecureBuffSecSysRoleEnablesPKey pkey = (SecureBuffSecSysRoleEnablesPKey)(schema.getSecureBuffFactory().getFactorySecSysRoleEnables().newPKey());
		pkey = (SecureBuffSecSysRoleEnablesPKey)Buff.getPKey();
		SecureBuffSecSysRoleEnables existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateSecSysRoleEnables",
				"Existing record not found",
				"Existing record not found",
				"SecSysRoleEnables",
				"SecSysRoleEnables",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateSecSysRoleEnables",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		SecureBuffSecSysRoleEnablesBySysRoleIdxKey existingKeySysRoleIdx = (SecureBuffSecSysRoleEnablesBySysRoleIdxKey)schema.getSecureBuffFactory().getFactorySecSysRoleEnables().newBySysRoleIdxKey();
		existingKeySysRoleIdx.setRequiredSecSysRoleId( existing.getRequiredSecSysRoleId() );

		SecureBuffSecSysRoleEnablesBySysRoleIdxKey newKeySysRoleIdx = (SecureBuffSecSysRoleEnablesBySysRoleIdxKey)schema.getSecureBuffFactory().getFactorySecSysRoleEnables().newBySysRoleIdxKey();
		newKeySysRoleIdx.setRequiredSecSysRoleId( Buff.getRequiredSecSysRoleId() );

		SecureBuffSecSysRoleEnablesByNameIdxKey existingKeyNameIdx = (SecureBuffSecSysRoleEnablesByNameIdxKey)schema.getSecureBuffFactory().getFactorySecSysRoleEnables().newByNameIdxKey();
		existingKeyNameIdx.setRequiredEnableName( existing.getRequiredEnableName() );

		SecureBuffSecSysRoleEnablesByNameIdxKey newKeyNameIdx = (SecureBuffSecSysRoleEnablesByNameIdxKey)schema.getSecureBuffFactory().getFactorySecSysRoleEnables().newByNameIdxKey();
		newKeyNameIdx.setRequiredEnableName( Buff.getRequiredEnableName() );

		// Check unique indexes

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableSecSysRole().readDerivedByIdIdx( Authorization,
						Buff.getRequiredSecSysRoleId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateSecSysRoleEnables",
						"Container",
						"Container",
						"SecSysRoleEnablesSysRole",
						"SecSysRoleEnablesSysRole",
						"SecSysRole",
						"SecSysRole",
						null );
				}
			}
		}

		// Update is valid

		Map< SecureBuffSecSysRoleEnablesPKey, SecureBuffSecSysRoleEnables > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictBySysRoleIdx.get( existingKeySysRoleIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictBySysRoleIdx.containsKey( newKeySysRoleIdx ) ) {
			subdict = dictBySysRoleIdx.get( newKeySysRoleIdx );
		}
		else {
			subdict = new HashMap< SecureBuffSecSysRoleEnablesPKey, SecureBuffSecSysRoleEnables >();
			dictBySysRoleIdx.put( newKeySysRoleIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByNameIdx.get( existingKeyNameIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByNameIdx.containsKey( newKeyNameIdx ) ) {
			subdict = dictByNameIdx.get( newKeyNameIdx );
		}
		else {
			subdict = new HashMap< SecureBuffSecSysRoleEnablesPKey, SecureBuffSecSysRoleEnables >();
			dictByNameIdx.put( newKeyNameIdx, subdict );
		}
		subdict.put( pkey, Buff );

		return(Buff);
	}

	@Override
	public void deleteSecSysRoleEnables( ISecureAuthorization Authorization,
		ISecureSecSysRoleEnables iBuff )
	{
		final String S_ProcName = "SecureRamSecSysRoleEnablesTable.deleteSecSysRoleEnables() ";
		SecureBuffSecSysRoleEnables Buff = (SecureBuffSecSysRoleEnables)ensureRec(iBuff);
		int classCode;
		SecureBuffSecSysRoleEnablesPKey pkey = (SecureBuffSecSysRoleEnablesPKey)(Buff.getPKey());
		SecureBuffSecSysRoleEnables existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteSecSysRoleEnables",
				pkey );
		}
		SecureBuffSecSysRoleEnablesBySysRoleIdxKey keySysRoleIdx = (SecureBuffSecSysRoleEnablesBySysRoleIdxKey)schema.getSecureBuffFactory().getFactorySecSysRoleEnables().newBySysRoleIdxKey();
		keySysRoleIdx.setRequiredSecSysRoleId( existing.getRequiredSecSysRoleId() );

		SecureBuffSecSysRoleEnablesByNameIdxKey keyNameIdx = (SecureBuffSecSysRoleEnablesByNameIdxKey)schema.getSecureBuffFactory().getFactorySecSysRoleEnables().newByNameIdxKey();
		keyNameIdx.setRequiredEnableName( existing.getRequiredEnableName() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< SecureBuffSecSysRoleEnablesPKey, SecureBuffSecSysRoleEnables > subdict;

		dictByPKey.remove( pkey );

		subdict = dictBySysRoleIdx.get( keySysRoleIdx );
		subdict.remove( pkey );

		subdict = dictByNameIdx.get( keyNameIdx );
		subdict.remove( pkey );

	}
	@Override
	public void deleteSecSysRoleEnablesByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 SecSysRoleId,
		String EnableName )
	{
		SecureBuffSecSysRoleEnablesPKey key = (SecureBuffSecSysRoleEnablesPKey)(schema.getSecureBuffFactory().getFactorySecSysRoleEnables().newPKey());
		key.setRequiredSecSysRoleId( SecSysRoleId );
		key.setRequiredEnableName( EnableName );
		deleteSecSysRoleEnablesByIdIdx( Authorization, key );
	}

	@Override
	public void deleteSecSysRoleEnablesByIdIdx( ISecureAuthorization Authorization,
		ISecureSecSysRoleEnablesPKey PKey )
	{
		SecureBuffSecSysRoleEnablesPKey key = (SecureBuffSecSysRoleEnablesPKey)(schema.getSecureBuffFactory().getFactorySecSysRoleEnables().newPKey());
		key.setRequiredSecSysRoleId( PKey.getRequiredSecSysRoleId() );
		key.setRequiredEnableName( PKey.getRequiredEnableName() );
		SecureBuffSecSysRoleEnablesPKey argKey = key;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		SecureBuffSecSysRoleEnables cur;
		LinkedList<SecureBuffSecSysRoleEnables> matchSet = new LinkedList<SecureBuffSecSysRoleEnables>();
		Iterator<SecureBuffSecSysRoleEnables> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<SecureBuffSecSysRoleEnables> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (SecureBuffSecSysRoleEnables)(schema.getTableSecSysRoleEnables().readDerivedByIdIdx( Authorization,
				cur.getRequiredSecSysRoleId(),
				cur.getRequiredEnableName() ));
			deleteSecSysRoleEnables( Authorization, cur );
		}
	}

	@Override
	public void deleteSecSysRoleEnablesBySysRoleIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 argSecSysRoleId )
	{
		SecureBuffSecSysRoleEnablesBySysRoleIdxKey key = (SecureBuffSecSysRoleEnablesBySysRoleIdxKey)schema.getSecureBuffFactory().getFactorySecSysRoleEnables().newBySysRoleIdxKey();
		key.setRequiredSecSysRoleId( argSecSysRoleId );
		deleteSecSysRoleEnablesBySysRoleIdx( Authorization, key );
	}

	@Override
	public void deleteSecSysRoleEnablesBySysRoleIdx( ISecureAuthorization Authorization,
		ISecureSecSysRoleEnablesBySysRoleIdxKey argKey )
	{
		SecureBuffSecSysRoleEnables cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<SecureBuffSecSysRoleEnables> matchSet = new LinkedList<SecureBuffSecSysRoleEnables>();
		Iterator<SecureBuffSecSysRoleEnables> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<SecureBuffSecSysRoleEnables> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (SecureBuffSecSysRoleEnables)(schema.getTableSecSysRoleEnables().readDerivedByIdIdx( Authorization,
				cur.getRequiredSecSysRoleId(),
				cur.getRequiredEnableName() ));
			deleteSecSysRoleEnables( Authorization, cur );
		}
	}

	@Override
	public void deleteSecSysRoleEnablesByNameIdx( ISecureAuthorization Authorization,
		String argEnableName )
	{
		SecureBuffSecSysRoleEnablesByNameIdxKey key = (SecureBuffSecSysRoleEnablesByNameIdxKey)schema.getSecureBuffFactory().getFactorySecSysRoleEnables().newByNameIdxKey();
		key.setRequiredEnableName( argEnableName );
		deleteSecSysRoleEnablesByNameIdx( Authorization, key );
	}

	@Override
	public void deleteSecSysRoleEnablesByNameIdx( ISecureAuthorization Authorization,
		ISecureSecSysRoleEnablesByNameIdxKey argKey )
	{
		SecureBuffSecSysRoleEnables cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<SecureBuffSecSysRoleEnables> matchSet = new LinkedList<SecureBuffSecSysRoleEnables>();
		Iterator<SecureBuffSecSysRoleEnables> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<SecureBuffSecSysRoleEnables> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (SecureBuffSecSysRoleEnables)(schema.getTableSecSysRoleEnables().readDerivedByIdIdx( Authorization,
				cur.getRequiredSecSysRoleId(),
				cur.getRequiredEnableName() ));
			deleteSecSysRoleEnables( Authorization, cur );
		}
	}
}
